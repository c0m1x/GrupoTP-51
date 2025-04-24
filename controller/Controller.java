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
            gestor.adicionarUtilizador(nome, email, morada, plano);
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
                case "1" -> criarAlbum();
                case "2" -> {
                    List<String> dadosPlaylist = Text.mostrarCriarPlaylist();
                    // criarPlaylist(dadosPlaylist);
                }
                case "3" -> gestor.listarUtilizadores();
                case "4" -> gestor.listarAlbuns();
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
                    String email = gestor.getEmailUtilizadorAtual();
                    // reproduzirConteudo(email, tipo, id);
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

    private void criarAlbum() {
        List<String> dadosAlbum = Text.mostrarAdicionarAlbum();
        String nomeAlbum = dadosAlbum.get(0);
        String artista = dadosAlbum.get(1);

        try {
            gestor.iniciarCriacaoAlbum(nomeAlbum, artista);

            boolean adicionarMais = true;
            while (adicionarMais) {
                List<String> dadosMusica = Text.mostrarAdicionarMusica();
                try {
                    gestor.adicionarMusicaAoAlbum(
                        dadosMusica.get(0), // título
                        dadosMusica.get(1), // artista
                        dadosMusica.get(2), // editora
                        dadosMusica.get(3), // letra
                        dadosMusica.get(4), // notas
                        dadosMusica.get(5), // género
                        Double.parseDouble(dadosMusica.get(6)) // duração
                    );
                } catch (Exception e) {
                    System.out.println("❌ Erro ao adicionar música: " + e.getMessage());
                }

                String continuar = Text.perguntarSeAdicionaMaisMusica();
                if (!continuar.equalsIgnoreCase("s")) {
                    adicionarMais = false;
                }
            }

            gestor.finalizarCriacaoAlbum();
            Text.mostrarAlbumAdicionadoComSucesso();
        } catch (Exception e) {
            Text.mostrarErroAdicionarAlbum(e.getMessage());
        }
    }
}
