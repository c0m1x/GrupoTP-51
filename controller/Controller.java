package controller;
import java.util.*;
import model.*;
import observer.*;
import view.*;


public class Controller extends ObservableM implements ObserverM{
    private SpotifUMFacade gestor;

    public Controller(SpotifUMFacade modelo) {
        this.gestor = modelo;
        this.gestor.adicionarObserver(this); // Observa o modelo
    }
    
    @Override
    public void update(ObservableM source, Object dados) {
        this.notificarObservers(dados);
    }

    public void menuCorre() {
        boolean sair = false;
        while (!sair) {
            String escolha = Text.mostrarMenuInicial();
            switch (escolha) {
                case "1" -> {
                    List<String> dados = Text.mostrarCriarUtilizador();
                    criarUtilizador(dados);
                }
                case "2" -> {
                    String email = Text.mostrarEmailLogin();
                    try {
                        gestor.login(email);
                        menuUtilizador();
                        gestor.logout();
                    } catch (IllegalArgumentException e) {
                        Text.mostrarErroLogin(e.getMessage());
                    }
                }
                case "3" -> menuAdministrador();
                case "0" -> {
                    Text.mostrarSair();
                    sair = true;
                }
                default -> Text.mostrarOpcaoInvalida();
            }
        }
    }


    private void menuAdministrador() {
        boolean voltar = false;
        while (!voltar) {
            String escolha = Text.mostrarMenuAdministrador();
            switch (escolha) {
                case "1" ->{ 
                    List<String> dadosAlbum = Text.mostrarAdicionarAlbum();
                    criarAlbum(dadosAlbum);
                }
                case "2" -> {
                    List<String> dadosPlaylist = Text.mostrarCriarPlaylistAdmin();
                    criarPlaylistAdmin(dadosPlaylist);
                }
                case "3" -> gestor.listarUtilizadores();
                case "4" -> gestor.listarAlbuns();
                case "5" -> gestor.listarPlaylists();
                case "0" -> voltar = true;
                default -> Text.mostrarOpcaoInvalida();
            }
        }
    }

    private void menuUtilizador() {
        boolean voltar = false;
        while (!voltar) {
            String escolha = Text.mostrarMenuUtilizador();
            switch (escolha) {
                case "1" -> {
                    if (gestor.podeUtilizadorCriarPlaylist()) {
                        List<String> dadosPlaylist = Text.mostrarCriarPlaylistUtilizador();
                        try {
                            criarPlaylistUtilizador(dadosPlaylist);
                        } catch (IllegalArgumentException e) {
                            System.out.println("⚠️ Erro: " + e.getMessage());
                        }
                    } else {
                        Text.mostrarErroCriarPlaylist();
                    }                    
                }
                case "2" -> {
                    List<String> dados = Text.mostrarReproduzirConteudo();
                    String tipo = dados.get(0);
                    String id = dados.get(1);
                    reproduzirConteudo(tipo, id);
                }
                case "3" -> {
                    String email = Text.mostrarGerarPlaylistAutomatica();
                    // gerarPlaylist(email);
                }
                case "4" -> {
                    Text.mostrarMenuEstatisticas();
                    // mostrarEstatistica(Text.mostrarMenuEstatisticas());
                }
                case "5" -> {
                    gestor.listarPlaylistsPrivadas();
                }
                case "6" -> {
                    String nomePlaylist = Text.mostrarAdicionarPlaylistSistema();
                    try {
                        gestor.adicionarPlaylistDoSistemaAoUtilizador(nomePlaylist);
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Erro: " + e.getMessage());
                    }
                }
                case "0" -> voltar = true;
                default -> Text.mostrarOpcaoInvalida();
            }
        }
    }

    //CRIA USER
    private void criarUtilizador(List<String> dadosInput) {
        String nome = dadosInput.get(0);
        String email = dadosInput.get(1);
        String morada = dadosInput.get(2);
        String planoStr = dadosInput.get(3).toUpperCase();

        PlanoSubscricao plano = switch (planoStr) {
            case "FREE" -> new Free();
            case "PREMIUMBASE" -> new PremiumBase();
            case "PREMIUMTOP" -> new PremiumTop();
            default -> {
                Text.mostrarPlanoInvalido();
                yield new Free();
            }
        };

        try {
            gestor.criarUtilizador(nome, email, morada, plano);
        } catch (IllegalArgumentException e) {
            Text.mostrarErroUtilizador(e.getMessage());
        }
    }

    //CRIA ALBUM/MUSICA
    private void criarAlbum(List<String> dadosInput) {
        String nomeAlbum = dadosInput.get(0);
        String artista = dadosInput.get(1);
        List<Musica> musicas = new ArrayList<>();
    
        boolean adicionarMais = true;
        while (adicionarMais) {
            List<String> dadosMusica = Text.mostrarAdicionarMusica();
            String explicitaStr = Text.perguntarSeMusicaExplicita(); 
            String multimediaStr = Text.perguntarSeMusicaMultimedia(); 
    
            try {
                String videoUrl = "";
                if (multimediaStr.equalsIgnoreCase("s")) {
                    videoUrl = Text.perguntarUrlMusica();
                }
    
                boolean explicita = explicitaStr.equalsIgnoreCase("s");
    
                Musica m = new Musica(
                    dadosMusica.get(0), // nome
                    dadosMusica.get(1), // artista
                    dadosMusica.get(2), // editora
                    dadosMusica.get(3), // letra
                    dadosMusica.get(4), // notas
                    dadosMusica.get(5), // género
                    Double.parseDouble(dadosMusica.get(6)), // duração
                    explicita,
                    videoUrl
                );
    
                musicas.add(m);
            } catch (Exception e) {
                System.out.println("❌ Erro ao adicionar música: " + e.getMessage());
            }
    
            String resposta = Text.perguntarSeAdicionaMaisMusica();
            adicionarMais = resposta.equalsIgnoreCase("s");
        }
    
        try {
            gestor.criarAlbum(nomeAlbum, artista, musicas);
        } catch (Exception e) {
            Text.mostrarErroAdicionarAlbum(e.getMessage());
        }
    }
    
    
    //CRIA PLAYLIST
    private void criarPlaylistUtilizador(List<String> dadosPlaylist) {
        String nome = dadosPlaylist.get(0);
        boolean publica = dadosPlaylist.get(1).equalsIgnoreCase("s");
    
        List<Musica> musicas = new ArrayList<>();
        for (int i = 2; i < dadosPlaylist.size(); i += 2) {
            
            if (i + 1 >= dadosPlaylist.size()) break;

            String nomeAlbum = dadosPlaylist.get(i);
            String nomeMusica = dadosPlaylist.get(i + 1);
            try {
                Musica m = gestor.procurarMusica(nomeAlbum, nomeMusica);
                musicas.add(m);
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️ Erro ao adicionar música: " + e.getMessage());
            }
        }
        gestor.criarPlaylist(nome, musicas, publica);
    }
    
    private void criarPlaylistAdmin(List<String> dadosPlaylist) {
        String nome = dadosPlaylist.get(0);
    
        List<Musica> musicas = new ArrayList<>();
        for (int i = 1; i < dadosPlaylist.size(); i += 2) {
            
            if (i + 1 >= dadosPlaylist.size()) break;
            
            String nomeAlbum = dadosPlaylist.get(i);
            String nomeMusica = dadosPlaylist.get(i + 1);
            try {
                Musica m = gestor.procurarMusica(nomeAlbum, nomeMusica);
                musicas.add(m);
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️ Erro ao adicionar música: " + e.getMessage());
            }
        }
        gestor.criarPlaylistPublicaAdmin(nome, musicas);
    }
    
    private void reproduzirConteudo(String tipo, String id) {
        try {
            Utilizador utilizador = gestor.getUtilizadorAtual();
            if (utilizador == null) {
                Text.mostrarErroReproduzir("Nenhum utilizador com sessão ativa.");
                return;
            }
    
            Playable conteudo;
            String nome;
    
            switch (tipo.toLowerCase()) {
                case "album" -> {
                    conteudo = gestor.procurarAlbum(id);
                    if (conteudo == null) {
                        Text.mostrarErroReproduzir("Álbum não encontrado: " + id);
                        return;
                    }
                    nome = id;
                }
                case "playlist" -> {
                    conteudo = gestor.procurarPlaylist(id);
                    if (conteudo == null) {
                        Text.mostrarErroReproduzir("Playlist não encontrada: " + id);
                        return;
                    }
                    nome = id;
                }
                case "musica" -> {
                    Musica musica = gestor.procurarMusicaEmTodosAlbuns(id);
                    if (musica == null) {
                        Text.mostrarErroReproduzir("Música não encontrada: " + id);
                        return;
                    }
                    List<Musica> unica = new ArrayList<>();
                    unica.add(musica);
                    conteudo = new Playlist("Música única: " + id, unica);
                    nome = id;
                }
                default -> {
                    Text.mostrarErroReproduzir("Tipo de conteúdo inválido: " + tipo);
                    return;
                }
            }
    
            String modo = utilizador.getPlano() instanceof Free
                ? utilizador.getPlano().getModoReproducao()
                : Text.perguntarModoReproducao();
    
            // Reproduzir de acordo com o modo
            if (modo.equalsIgnoreCase("aleatorio")) {
                conteudo.reproduzirAleatorio(utilizador);
            } else {
                conteudo.reproduzirNormal(utilizador);
            }
    
            Text.mostrarModoReproducao(tipo, nome, modo);
    
            boolean sair = false;
            while (!sair) {
                Musica atual = conteudo.getMusicaAtual();
                if (atual == null) {
                    System.out.println("⚠️ Não há música atual.");
                    break;
                }
                System.out.println("\n🎶 Música atual: " + atual.getNome());
                String acao = Text.perguntarAcaoReproducao();
                switch (acao.toLowerCase()) {
                    case "a" -> conteudo.avancar(utilizador);
                    case "r" -> conteudo.retroceder(utilizador);
                    case "s" -> sair = true;
                    default -> System.out.println("❌ Opção inválida.");
                }
            }
    
        } catch (Exception e) {
            Text.mostrarErroReproduzir("Erro ao reproduzir conteúdo: " + e.getMessage());
        }
    }

}
