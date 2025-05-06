package view;

import controller.Controller;
import observer.*;
import java.util.*;

public class MainView implements ObserverM {
    private static final Scanner scanner = new Scanner(System.in);
    private Controller controlador;

    public MainView(Controller controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this);
    }

    public void correrMenu() {
        boolean sair = false;
        while (!sair) {
            mostrarMenuInicial();
            String opcao = scanner.nextLine();
            sair = controlador.escolherOpcao(opcao);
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
                case "MENU_ADMIN" -> controlador.iniciarViewAdmin();
                case "MENU_USER" -> controlador.iniciarViewUser(); 
                case "OPCAO_INVALIDA" -> mostrarOpcaoInvalida();
                case "UTILIZADOR_NAO_EXISTE" -> mostrarErroUtilizador("Utilizador não encontrado.");
                case "UTILIZADOR_EXISTE" -> mostrarErroUtilizador("Já existe um utilizador com esse email.");
                case "Utilizador criado com sucesso" -> mostrarMensagemSucesso("Utilizador criado com sucesso!");
                case "Login efetuado com sucesso" -> mostrarMensagemSucesso("Login efetuado com sucesso");
                case "SAIR" -> mostrarSair();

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
    
        System.out.print("Nome: ");
        dados.add(scanner.nextLine());
    
        System.out.print("Email: ");
        dados.add(scanner.nextLine());
    
        System.out.print("Morada: ");
        dados.add(scanner.nextLine());
    
        System.out.print("Plano (Free, PremiumBase, PremiumTop): ");
        dados.add(scanner.nextLine());
    
        return dados;
    }
    
    

    // ---------- MÉTODOS AUXILIARES ----------


    private String mostrarEmailLogin() {
        System.out.print("Email: ");
        return scanner.nextLine();
    }

    private void mostrarSair() {
        System.out.println("A sair... Até à próxima! 👋");
    }

    private void mostrarOpcaoInvalida() {
        System.out.println("Opção inválida. Tente novamente.");
    }

    private void mostrarErroUtilizador(String erro) {
        System.out.println("Erro: " + erro);
    }

    private void mostrarMensagemSucesso(String msg) {
        System.out.println(msg);
    }
    

}

