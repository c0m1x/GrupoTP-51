package view;

import controller.ControllerUser;
import exceptions.ErroGuardarFicheiroException;
import java.util.*;
import observer.*;


public class UserView implements ObserverM {
    private static final Scanner scanner = new Scanner(System.in);
    private final ControllerUser controlador;

    public UserView(ControllerUser controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this);
    }

    public void correrMenu() {
        boolean sair = false;
        while (!sair) {
            String escolha = mostrarMenuUtilizador();
            sair = controlador.escolherOpcao(escolha);
        }
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (!(dados instanceof String msg)) return;

        if (source != controlador) return;

        switch (msg) {
            case "PEDIR_DADOS_CRIAR_PLAYLIST" -> {
                try {
                    menuCriarPlaylist();
                } catch (ErroGuardarFicheiroException e) {
                    System.out.println("Erro ao guardar a playlist: " + e.getMessage());
                }
            }
            case "PEDIR_DADOS_REPRODUZIR" -> {
                try {
                    menuReproducao();
                } catch (ErroGuardarFicheiroException e) {
                    System.out.println("Erro na reprodução: " + e.getMessage());
                }
            }
            case "PEDIR_DADOS_ADICIONAR_PLAYLIST" -> {
                try {
                    menuAdicionarPlaylistSistema();
                } catch (ErroGuardarFicheiroException e) {
                    System.out.println("Erro ao guardar a playlist: " + e.getMessage());
                }
            }
            case "PEDIR_DADOS_ADICIONAR_ALBUM" -> {
                try {
                    menuAdicionarAlbumSistema();
                } catch (ErroGuardarFicheiroException e) {
                    System.out.println("Erro ao guardar o album: " + e.getMessage());
                }
            }
            case "LISTAR_BIBLIOTECA" -> controlador.listarBiblioteca();
            case "SAIR_USER" -> System.out.println(" A voltar ao menu principal...");
            case "OPCAO_INVALIDA_USER" -> System.out.println(" Opção inválida. Tente novamente.");
            default -> {
                // Processamos mensagens que não são comandos como mensagens para exibir
                if (!msg.startsWith("PEDIR_") && !msg.startsWith("REPRODUCAO_"))
                    System.out.println(msg);
            }
        }
    }


    // ---------- MENUS PRINCIPAIS ----------
    private static String mostrarMenuUtilizador() {
        System.out.println("\n📋 Menu Utilizador:");
        System.out.println("1. Criar playlist");
        System.out.println("2. Reproduzir conteúdo");
        System.out.println("3. Gerar playlist automática");
        System.out.println("4. Listar Biblioteca do Utilizador");
        System.out.println("5. Adicionar Playlist à biblioteca");
        System.out.println("6. Adicionar Album à biblioteca");
        System.out.println("7. Ver pontos acumulados");
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }

    // ---------- MENUS SECUNDÁRIOS ----------
    private void menuCriarPlaylist() throws ErroGuardarFicheiroException{
        System.out.println("\n🎵 Criar nova playlist personalizada");
        System.out.print("Nome da playlist: ");
        String nome = scanner.nextLine();

        System.out.print("A playlist será pública? (s/n): ");
        boolean publica = scanner.nextLine().trim().equalsIgnoreCase("s");

        List<String> dadosMusicas = new ArrayList<>();
        boolean adicionarMais = true;
        while (adicionarMais) {
            System.out.print("Nome do álbum da música: ");
            dadosMusicas.add(scanner.nextLine());
            System.out.print("Nome da música: ");
            dadosMusicas.add(scanner.nextLine());

            System.out.print("Adicionar outra música? (s/n): ");
            adicionarMais = scanner.nextLine().trim().equalsIgnoreCase("s");
        }

        controlador.processarCriarPlaylist(nome, publica, dadosMusicas);
    }

    private void menuReproducao() throws ErroGuardarFicheiroException {
        List<String> dados = mostrarReproduzirConteudo();
        String tipo = dados.get(0);
        String id = dados.get(1);
    
        String modo;
        if (tipo.equals("musica")) {
            modo = "normal"; 
        } else if (controlador.utilizadorEhFree()) {
            modo = controlador.modoReproducaoDefault();
        } else {
            modo = perguntarModoReproducao();
        }
    
        controlador.processarReproducao(tipo, id, modo);
    
        while (true) {
            String nome = controlador.getNomeMusicaAtual();
            if (nome == null) {
                System.out.println("Sem música atual.");
                break;
            }
    
            StringBuilder sufixo = new StringBuilder();
            if (controlador.musicaAtualEhExplicita()) {
                sufixo.append(" [E]");
            }
            if (controlador.musicaAtualEhMultimedia()) {
                String link = controlador.getLinkMusicaAtual();
                if (link != null) {
                    sufixo.append(" [link: ").append(link).append("]");
                }
            }
    
            System.out.println("\nA tocar: " + nome + sufixo);
            System.out.println("Letra:\n" + controlador.getLetraMusicaAtual());
    
            switch (perguntarAcaoReproducao().toLowerCase()) {
                case "a" -> controlador.avancarMusica();
                case "r" -> controlador.retrocederMusica();
                case "f" -> controlador.alternarFavorito();
                case "s" -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
    
    
    
    
    private void menuAdicionarPlaylistSistema() throws ErroGuardarFicheiroException{
        System.out.print("Nome da playlist a adicionar: ");
        String nome = scanner.nextLine();
        controlador.processarAdicionarPlaylist(nome);
    }

    private void menuAdicionarAlbumSistema() throws ErroGuardarFicheiroException{
        System.out.print("Nome do Album a adicionar: ");
        String nome = scanner.nextLine();
        controlador.processarAdicionarAlbum(nome);
    }

    // ---------- MÉTODOS AUXILIARES ----------
    private static List<String> mostrarReproduzirConteudo() {
        List<String> dados = new ArrayList<>();
        System.out.println("\n▶️ Reproduzir conteúdo");
        System.out.println("1. Playlist");
        System.out.println("2. Música");
        System.out.println("3. Álbum");

        String tipo = "";
        while (tipo.isEmpty()) {
            switch (scanner.nextLine().trim()) {
                case "1" -> tipo = "playlist";
                case "2" -> tipo = "musica";
                case "3" -> tipo = "album";
                default -> System.out.println("❌ Opção inválida. Escolha 1, 2 ou 3.");
            }
        }

        System.out.print("Nome do conteúdo: ");
        dados.add(tipo);
        dados.add(scanner.nextLine().trim());
        return dados;
    }

    private static String perguntarModoReproducao() {
        System.out.println("Escolha o modo de reprodução:");
        System.out.println("1. Normal");
        System.out.println("2. Aleatório");

        while (true) {
            String opcao = scanner.nextLine().trim();
            switch (opcao) {
                case "1" -> { return "normal"; }
                case "2" -> { return "aleatorio"; }
                default -> System.out.println("❌ Opção inválida. Escolha 1 ou 2.");
            }
        }
    }

    private static String perguntarAcaoReproducao() {
        System.out.println("\n🎵 Ações disponíveis:");
        System.out.println("A - Avançar");
        System.out.println("R - Retroceder");
        System.out.println("F - Adicionar/Remover Favorito");
        System.out.println("S - Sair");
        System.out.print("Escolha: ");
        return scanner.nextLine().trim();
    }

}