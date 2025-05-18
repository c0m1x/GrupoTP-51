package view;

import controller.Controller;
import exceptions.ErroGuardarFicheiroException;
import observer.*;
import java.util.*;

public class MainView implements ObserverM {
    private static final Scanner scanner = new Scanner(System.in);
    private Controller controlador;

    /**
     * Construtor da classe MainView.
     * 
     * @param controlador Instância do controlador que gerencia a lógica.
     */
    public MainView(Controller controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this);
    }

    /**
     * Método principal que inicia o menu inicial do sistema.
     */
    public void correrMenu() {
        boolean sair = false;
        while (!sair) {
            mostrarMenuInicial();
            String opcao = scanner.nextLine();
            sair = controlador.escolherOpcao(opcao);
        }
    }

    /**
     * Método que exibe o menu inicial e processa a escolha do utilizador.
     * 
     * @return A opção escolhida pelo utilizador.
     */
    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg) {
            switch (msg) {
                case "CRIAR_UTILIZADOR" -> {
                    {
                    try {
                    List<String> dadosUtilizador = mostrarCriarUtilizador();
                    controlador.processarCriacaoUtilizador(dadosUtilizador);
                    } catch (ErroGuardarFicheiroException e) {
                        System.out.println("Erro ao guardar o utilizador");
                    }
                }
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
                case "Utilizador criado com sucesso" -> System.out.println("Utilizador criado com sucesso!");
                case "Login efetuado com sucesso" -> System.out.println("Login efetuado com sucesso");
                case "SAIR" -> mostrarSair();
                default -> {
                    if (msg.contains("carregados com sucesso")) {
                        System.out.println(msg);
                    } else {
                        // Qualquer outra mensagem não tratada
                        System.out.println(msg);
                    }
                }
            }
        }
    }



    // ---------- MENUS PRINCIPAIS ----------

    /**
     * Método que exibe o menu inicial do sistema.
     */
    private void mostrarMenuInicial() {
        System.out.println("\nBem-vindo ao SpotifUM 🎵");
        System.out.println("1. Criar novo utilizador");
        System.out.println("2. Login como utilizador");
        System.out.println("3. Modo administrador");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // ---------- MENUS SECUNDÁRIOS ----------

    /**
     * Método que exibe o menu de criação de utilizador.
     * 
     * @return Lista com os dados do utilizador.
     */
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


    /**
     * Método que exibe o menu de login do utilizador.
     * 
     * @return O email do utilizador.
     */
    private String mostrarEmailLogin() {
        System.out.print("Email: ");
        return scanner.nextLine();
    }

    /**
     * Método que exibe uma mensagem de saída.
     */
    private void mostrarSair() {
        System.out.println("A sair... Até à próxima! ");
    }

    /**
     * Método que exibe uma mensagem de erro ao utilizador.
     * 
     * @param erro Mensagem de erro a ser exibida.
     */
    private void mostrarOpcaoInvalida() {
        System.out.println("Opção inválida. Tente novamente.");
    }

    /**
     * Método que exibe uma mensagem de erro ao utilizador.
     * 
     * @param erro Mensagem de erro a ser exibida.
     */
    private void mostrarErroUtilizador(String erro) {
        System.out.println("Erro: " + erro);
    }

    

}

