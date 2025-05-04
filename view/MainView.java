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
            mostrarMenuInicial(); // View apenas mostra
            String opcao = scanner.nextLine();
            sair = controlador.escolherOpcao(opcao); // Controlador decide o que fazer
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
                case "ERRO_LOGIN" -> mostrarErroLogin();
                case "SAIR" -> mostrarSair();
                case "OPCAO_INVALIDA" -> mostrarOpcaoInvalida();
                case "ERRO_CRIACAO" -> mostrarErroUtilizador("Erro ao criar utilizador.");
            }
        }
    }

    // ---------- MENUS PRINCIPAIS ----------
    private void mostrarMenuInicial() {
        System.out.println("\n🎵 Bem-vindo ao SpotifUM 🎵");
        System.out.println("1. Criar novo utilizador");
        System.out.println("2. Login como utilizador");
        System.out.println("3. Modo administrador");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // ---------- MENUS SECUNDÁRIOS ----------

    private List<String> mostrarCriarUtilizador() {
        List<String> dados = new ArrayList<>();
        System.out.println("\n👤 Criar novo utilizador");
    
        // Nome
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        if (!validarNome(nome)) {
            dados.add("Desconhecido");
            controlador.notificarObservers("NOME_INVALIDO");
        } else {
            dados.add(nome);
        }
    
        // Email
        System.out.print("Email: ");
        String email = scanner.nextLine();
        if (!validarEmail(email)) {
            dados.add("invalido@email.com");
            controlador.notificarObservers("EMAIL_INVALIDO");
        } else {
            dados.add(email);
        }
    
        // Morada
        System.out.print("Morada: ");
        String morada = scanner.nextLine();
        if (!validarMorada(morada)) {
            dados.add("Morada desconhecida");
            controlador.notificarObservers("MORADA_INVALIDA");
        } else {
            dados.add(morada);
        }
    
        // Plano
        System.out.print("Plano (Free, PremiumBase, PremiumTop): ");
        String plano = scanner.nextLine();
        if (!validarPlano(plano)) {
            dados.add("Free");
            controlador.notificarObservers("PLANO_INVALIDO");
        } else {
            dados.add(plano);
        }
    
        return dados;
    }
    

    // ---------- MÉTODOS AUXILIARES ----------


    private String mostrarEmailLogin() {
        System.out.print("Email: ");
        return scanner.nextLine();
    }

    private void mostrarErroLogin() {
        System.out.println("Email inválido ou utilizador inexistente.");
    }

    private void mostrarSair() {
        System.out.println("A sair... Até à próxima! 👋");
    }

    private void mostrarOpcaoInvalida() {
        System.out.println("Opção inválida. Tente novamente.");
    }

    private void mostrarErroUtilizador(String erro) {
        System.out.println("❌ Erro: " + erro);
    }

    // ---------- MÉTODOS Validação ----------

    public static boolean validarEmail(String email) {
        if (email == null || email.isBlank()) return false;
        String[] partes = email.split("@");
        if (partes.length != 2) return false;
        String antesDoArroba = partes[0];
        String depoisDoArroba = partes[1];
        if (antesDoArroba.isBlank() || depoisDoArroba.isBlank()) return false;
        if (!depoisDoArroba.contains(".")) return false;
        for (String parte : depoisDoArroba.split("\\.")) {
            if (parte.isBlank()) return false;
        }
        return true;
    }

    public static boolean validarNome(String nome) {
        return nome != null && !nome.isBlank() && nome.length() >= 2;
    }

    public static boolean validarMorada(String morada) {
        return morada != null && !morada.isBlank();
    }

    public static boolean validarPlano(String plano) {
        if (plano == null || plano.isBlank()) return false;
        String p = plano.trim().toLowerCase();
        return p.equals("free") || p.equals("premiumbase") || p.equals("premiumtop");
    }

    public static boolean validarTipoConteudo(String tipo) {
        if (tipo == null || tipo.isBlank()) return false;
        String t = tipo.trim().toLowerCase();
        return t.equals("musica") || t.equals("playlist");
    }
}

