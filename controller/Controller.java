import java.util.*;
import view.Text;

public class Controller {
    private SpotifUMFacade gestor = new SpotifUMFacade();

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
                        Text.mostrarLoginSucesso();
                        menuUtilizador();
                        gestor.logout(); // limpa sessão ao sair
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

        Utilizador novo = new Utilizador(nome, email, morada, plano);
        try {
            gestor.adicionarUtilizador(novo);
            Text.mostrarUtilizadorCriado();
        } catch (IllegalArgumentException e) {
            Text.mostrarErroUtilizador(e.getMessage());
        }
    }

    private void menuAdministrador() {
        boolean voltar = false;
        while (!voltar) {
            String escolha = Text.mostrarMenuAdministrador();
            switch (escolha) {
                case "1" -> { // Agora o "2" cria o álbum + músicas
                    List<String> dadosAlbum = Text.mostrarAdicionarAlbumComMusicas();
                    adicionarAlbumComMusicas(dadosAlbum);
                }
                case "2" -> {
                    List<String> dadosPlaylist = Text.mostrarCriarPlaylist();
                    // criarPlaylist(dadosPlaylist);
                }
                case "3" -> gestor.listarUtilizadores();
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
                case "2" -> {
                    List<String> dados = Text.mostrarReproduzirConteudo();
                    String tipo = dados.get(0);
                    String id = dados.get(1);
                    Utilizador u = gestor.getUtilizadorAtual();
                    // reproduzirConteudo(u, tipo, id);
                }
                case "3" -> {
                    String email = Text.mostrarGerarPlaylistAutomatica();
                    // gerarPlaylist(email);
                }
                case "4" -> {
                    Text.mostrarMenuEstatisticas();
                    //String est = Text.mostrarMenuEstatisticas();
                    // mostrarEstatistica(est);
                }
                case "5" -> Text.mostrarGuardarEstado();
                case "6" -> Text.mostrarCarregarEstado();
                case "0" -> voltar = true;
                default -> Text.mostrarOpcaoInvalida();
            }
        }
    }

    private void adicionarAlbumComMusicas(List<String> dadosAlbum) {
        try {
            String nomeAlbum = dadosAlbum.get(0);
            String artista = dadosAlbum.get(1); // usado em cada música
            String generoAlbum = dadosAlbum.get(2); // não usado na classe Album, mas pode ser útil no futuro
            int numMusicas = Integer.parseInt(dadosAlbum.get(3));
    
            List<Musica> musicas = new ArrayList<>();
            for (int i = 0; i < numMusicas; i++) {
                int offset = 4 + i * 7;
                String nome = dadosAlbum.get(offset);              // Título da música
                String nomeEditora = dadosAlbum.get(offset + 1);
                String letra = dadosAlbum.get(offset + 2);
                String notasMusicais = dadosAlbum.get(offset + 3);
                String genero = dadosAlbum.get(offset + 4);
                double duracao = Double.parseDouble(dadosAlbum.get(offset + 5));
                String id = dadosAlbum.get(offset + 6);
    
                Musica m = new Musica(nome, artista, nomeEditora, letra, notasMusicais, genero, duracao, id);
                musicas.add(m);
            }
    
            Album album = new Album(nomeAlbum, musicas);
            gestor.adicionarAlbum(album);
            Text.mostrarAlbumAdicionadoComSucesso();
        } catch (Exception e) {
            Text.mostrarErroAdicionarAlbum("Erro ao adicionar álbum: " + e.getMessage());
        }
    }
    
    
}