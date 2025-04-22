import java.util.*;
import view.Text;

public class Controller {

    private static final Scanner scanner = new Scanner(System.in);
    private GestorUtilizador gestorUtilizador = new GestorUtilizador();
    private GestorLogin gestorLogin = new GestorLogin();

    public void menuCorre() {
        boolean sair = false;
        while (!sair) {
            Text.mostrarMenuInicial();
            String escolha = scanner.nextLine();

            switch (escolha) {
                case "1" -> {
                    List<String> dados = Text.mostrarCriarUtilizador();
                    criarUtilizador(dados);
                }
                case "2" -> {
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    try {
                        gestorLogin.login(email, gestorUtilizador);
                        System.out.println("✅ Login com sucesso!");
                        menuUtilizador();
                        gestorLogin.logout(); // limpa sessão ao sair do menu
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                }
                
                case "3" -> menuAdministrador();
                case "0" -> {
                    System.out.println("A sair... Até à próxima! 👋");
                    sair = true;
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private void criarUtilizador(List<String> dados) {
        String nome = dados.get(0);
        String email = dados.get(1);
        String morada = dados.get(2);
        String planoStr = dados.get(3).toUpperCase();

        PlanoSubscricao plano;
        switch (planoStr) {
            case "FREE" -> plano = new Free();
            case "PREMIUMBASE" -> plano = new PremiumBase();
            case "PREMIUMTOP" -> plano = new PremiumTop();
            default -> {
                System.out.println("⚠️ Plano inválido, a definir como FREE por defeito.");
                plano = new Free();
            }
        }

        Utilizador novo = new Utilizador(nome, email, morada, plano);
        try {
            gestorUtilizador.adicionarUtilizador(novo);
            gestorUtilizador.guardarEmFicheiroBinario("utilizadores.bin");
            System.out.println("✅ Utilizador criado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    private void menuAdministrador() {
        boolean voltar = false;
        while (!voltar) {
            Text.mostrarMenuAdministrador();
            String escolha = scanner.nextLine();
            switch (escolha) {
                case "1" -> {
                    List<String> dadosMusica = Text.mostrarAdicionarMusica();
                    // adicionarMusica(dadosMusica);
                }
                case "2" -> {
                    List<String> dadosAlbum = Text.mostrarAdicionarAlbum();
                    // adicionarAlbum(dadosAlbum);
                }
                case "3" -> {
                    List<String> dadosPlaylist = Text.mostrarCriarPlaylist();
                    // criarPlaylist(dadosPlaylist);
                }
                case "4" -> gestorUtilizador.listarUtilizadores();
                case "0" -> voltar = true;
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private void menuUtilizador() {
        boolean voltar = false;
        while (!voltar) {
            Text.mostrarMenuUtilizador();
            String escolha = scanner.nextLine();
            switch (escolha) {
                case "2" -> {
                    List<String> dados = Text.mostrarReproduzirConteudo(); // já não precisas do email
                    String tipo = dados.get(0);
                    String id = dados.get(1);
                    Utilizador u = gestorLogin.getUtilizadorAtual();
                    // reproduzirConteudo(u, tipo, id);
                }
                case "3" -> {
                    String email = Text.mostrarGerarPlaylistAutomatica();
                    // gerarPlaylist(email);
                }
                case "4" -> {
                    Text.mostrarMenuEstatisticas();
                    String est = scanner.nextLine();
                    // mostrarEstatistica(est);
                }
                case "5" -> Text.mostrarGuardarEstado(); // guardarEstado()
                case "6" -> Text.mostrarCarregarEstado(); // carregarEstado()
                case "0" -> voltar = true;
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}

