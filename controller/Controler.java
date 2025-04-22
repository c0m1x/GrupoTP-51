import view.Text;
import java.util.Scanner;

public class Controler {

    private static final Scanner scanner = new Scanner(System.in);

    public void menuCorre() {
        boolean sair = false;
        while (!sair) {
            Text.mostrarMenuInicial();
            String escolha = scanner.nextLine();

            switch (escolha) {
                case "1" -> menuPrincipal(); // login
                case "0" -> {
                    System.out.println("A sair... Até à próxima! 👋");
                    sair = true;
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private void menuPrincipal() {
        boolean voltar = false;
        while (!voltar) {
            Text.mostrarMenuPrincipal();
            String escolha = scanner.nextLine();

            switch (escolha) {
                case "1" -> {
                    Text.mostrarCriarUtilizador();
                    // Aqui lês os dados e chamas o método correspondente
                    // ex: criarUtilizador();
                }
                case "2" -> {
                    Text.mostrarAdicionarMusica();
                    // adicionarMusica();
                }
                case "3" -> {
                    Text.mostrarAdicionarAlbum();
                    // adicionarAlbum();
                }
                case "4" -> {
                    Text.mostrarCriarPlaylist();
                    // criarPlaylist();
                }
                case "5" -> {
                    Text.mostrarReproduzirConteudo();
                    // reproduzirConteudo();
                }
                case "6" -> {
                    Text.mostrarGerarPlaylistAutomatica();
                    // gerarPlaylist();
                }
                case "7" -> {
                    Text.mostrarMenuEstatisticas();
                    String estatistica = scanner.nextLine();
                    // mostrarEstatistica(estatistica);
                }
                case "8" -> {
                    Text.mostrarGuardarEstado();
                    // guardarEstado();
                }
                case "9" -> {
                    Text.mostrarCarregarEstado();
                    // carregarEstado();
                }
                case "0" -> {
                    System.out.println("A voltar ao menu de login...");
                    voltar = true;
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
