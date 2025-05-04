package view;

import controller.Controller;
import observer.*;
import java.util.*;

public class MainView implements ObserverM {
    private static final Scanner scanner = new Scanner(System.in);
    private Controller controlador;
    private AdminView adminView;
    private UserView userView;

    public MainView(Controller controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this);
        this.adminView = new AdminView(controlador.getAdminController());
        this.userView = new UserView(controlador.getUserController());
    }

    public void correrMenu() {
        boolean sair = false;
        while (!sair) {
            mostrarMenuInicial();
            String opcao = scanner.nextLine();
            sair = controlador.escolherOpcao(opcao); // agora devolve booleano: se é para sair
        }
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg) {
            switch (msg) {
                case "CRIAR_UTILIZADOR" -> {
                    List<String> dadosUtilizador = mostrarCriarUtilizador();
                    controlador.processarCriacaoUtilizador(dadosUtilizador);
                }
                case "LOGIN_UTILIZADOR" -> {
                    String email = mostrarEmailLogin();
                    controlador.processarLoginUtilizador(email);
                }
                case "MENU_ADMIN" -> adminView.correrMenu();
                case "MENU_USER" -> userView.correrMenu();
                case "ERRO_LOGIN" -> mostrarErroLogin("Email inválido ou utilizador inexistente.");
                case "SAIR" -> mostrarSair();
                case "OPCAO_INVALIDA" -> mostrarOpcaoInvalida();
                case "ERRO_CRIACAO" -> mostrarErroUtilizador("Erro ao criar utilizador.");
                case "PLANO_INVALIDO" -> mostrarPlanoInvalido();
            }
        }
    }

    private void mostrarMenuInicial() {
        System.out.println("\n🎵 Bem-vindo ao SpotifUM 🎵");
        System.out.println("1. Criar novo utilizador");
        System.out.println("2. Login como utilizador");
        System.out.println("3. Modo administrador");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private String mostrarEmailLogin() {
        String email;
        do {
            System.out.print("Email: ");
            email = scanner.nextLine();
        } while (!validarEmail(email));
        return email;
    }

    private void mostrarErroLogin(String erro) {
        System.out.println("❌ " + erro);
    }

    private void mostrarSair() {
        System.out.println("A sair... Até à próxima! 👋");
    }

    private void mostrarOpcaoInvalida() {
        System.out.println("Opção inválida. Tente novamente.");
    }

    private List<String> mostrarCriarUtilizador() {
        List<String> dados = new ArrayList<>();
        System.out.println("\n👤 Criar novo utilizador");

        String nome;
        do {
            System.out.print("Nome: ");
            nome = scanner.nextLine();
        } while (!validarNome(nome));
        dados.add(nome);

        String email;
        do {
            System.out.print("Email: ");
            email = scanner.nextLine();
        } while (!validarEmail(email));
        dados.add(email);

        String morada;
        do {
            System.out.print("Morada: ");
            morada = scanner.nextLine();
        } while (!validarMorada(morada));
        dados.add(morada);

        String plano;
        do {
            System.out.print("Plano (Free, PremiumBase, PremiumTop): ");
            plano = scanner.nextLine();
            if (!validarPlano(plano)) {
                dados.add("Free");
                controlador.notificarObservers("PLANO_INVALIDO");
                break;
            }
        } while (!validarPlano(plano));
        dados.add(plano);

        return dados;
    }

    private void mostrarPlanoInvalido() {
        System.out.println("⚠️ Plano inválido, a definir como FREE por defeito.");
    }

    private void mostrarErroUtilizador(String erro) {
        System.out.println("❌ Erro: " + erro);
    }

    // Validadores
    private boolean validarEmail(String email) {
        return email != null && email.matches(".+@.+\\..+");
    }

    private boolean validarNome(String nome) {
        return nome != null && nome.length() >= 2;
    }

    private boolean validarMorada(String morada) {
        return morada != null && !morada.trim().isEmpty();
    }

    private boolean validarPlano(String plano) {
        return plano != null && (plano.equalsIgnoreCase("Free")
                || plano.equalsIgnoreCase("PremiumBase")
                || plano.equalsIgnoreCase("PremiumTop"));
    }
}
