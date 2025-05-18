package controller;

import java.util.*;
import Data.*;
import model.*;
import observer.*;
import view.AdminView;
import view.UserView;
import exceptions.*;


/**
 * Classe responsável por coordenar a interação entre o modelo (SpotifUMFacade)
 * e as diferentes interfaces de utilizador (AdminView e UserView).
 * Implementa o padrão Observer para reagir a mudanças no modelo e propagar notificações.
 *
 * Esta classe centraliza a lógica de fluxo principal da aplicação,
 * incluindo o menu inicial, criação e autenticação de utilizadores.
 */
public class Controller extends ObservableM implements ObserverM {
    private SpotifUMFacade gestor;
    private ControllerAdmin adminController;
    private ControllerUser userController;

    /**
     * Construtor da classe Controller.
     * Inicializa o modelo, associa os controladores específicos e regista-se como observador do modelo.
     *
     * @param modelo A fachada de acesso aos dados e funcionalidades principais (modelo)
     */
    public Controller(SpotifUMFacade modelo) {
        this.gestor = modelo;
        this.gestor.adicionarObserver(this); // Observa o modelo
        this.adminController = new ControllerAdmin(gestor);
        this.userController = new ControllerUser(gestor);
    }

    /**
     * Inicia a interface de administrador.
     * Cria uma nova instância de AdminView, liga-a ao respetivo controlador e inicia o seu menu.
     */
    public void iniciarViewAdmin() {
        boolean viewIniciada = false;
        if (!viewIniciada) {
            AdminView view = new AdminView(adminController);
            view.correrMenu();
            viewIniciada = true;
        }
    }

    /**
     * Inicia a interface de utilizador.
     * Cria uma nova instância de UserView, liga-a ao respetivo controlador e inicia o seu menu.
     */
    public void iniciarViewUser() {
        boolean viewIniciada = false;
        if (!viewIniciada) {
            UserView view = new UserView(userController);
            view.correrMenu();
            viewIniciada = true;
        }
    }

    /**
     * Método chamado automaticamente quando o modelo notifica os seus observadores.
     * Verifica se a mensagem recebida é destinada ao menu principal e, nesse caso,
     * reenvia a notificação para os observadores registados neste controlador.
     *
     * @param source Fonte da notificação (modelo)
     * @param dados Dados enviados (normalmente uma String com prefixo MAIN:)
     */
    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("MAIN:")) {
            this.notificarObservers(msg.substring(5));
        }
    }

    /**
     * Processa a escolha do utilizador no menu principal.
     * Consoante a opção, emite notificações apropriadas para os observadores.
     *
     * @param escolha A opção introduzida pelo utilizador
     * @return true se o utilizador optou por sair, false caso contrário
     */
    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> notificarObservers("CRIAR_UTILIZADOR");
            case "2" -> notificarObservers("LOGIN_UTILIZADOR");
            case "3" -> notificarObservers("MENU_ADMIN");
            case "0" -> {
                notificarObservers("SAIR");
                return true;
            }
            default -> notificarObservers("OPCAO_INVALIDA");
        }
        return false;
    }

    /**
     * Processa os dados inseridos pelo utilizador para criar uma nova conta.
     * Valida todos os campos e tenta registar o utilizador no sistema.
     *
     * @param dadosInput Lista com os dados de entrada: nome, email, morada, plano
     * @throws ErroGuardarFicheiroException Caso ocorra erro ao guardar os dados
     */
    public void processarCriacaoUtilizador(List<String> dadosInput) throws ErroGuardarFicheiroException {
        String nome = dadosInput.get(0);
        String email = dadosInput.get(1);
        String morada = dadosInput.get(2);
        String planoStr = dadosInput.get(3).toUpperCase();

        boolean dadosValidos = true;

        if (!ValidadorInput.validarNome(nome)) {
            notificarObservers("NOME_INVALIDO");
            dadosValidos = false;
        }

        if (!ValidadorInput.validarEmail(email)) {
            notificarObservers("EMAIL_INVALIDO");
            dadosValidos = false;
        }

        if (!ValidadorInput.validarMorada(morada)) {
            notificarObservers("MORADA_INVALIDA");
            dadosValidos = false;
        }

        if (!ValidadorInput.validarPlano(planoStr)) {
            notificarObservers("PLANO_INVALIDO");
            dadosValidos = false;
        }

        if (!dadosValidos) {
            notificarObservers("ERRO_CRIACAO");
            return;
        }

        PlanoSubscricao plano = switch (planoStr) {
            case "FREE" -> new Free();
            case "PREMIUMBASE" -> new PremiumBase();
            case "PREMIUMTOP" -> new PremiumTop();
            default -> new Free(); // Plano por omissão
        };

        try {
            gestor.criarUtilizador(nome, email, morada, plano);
        } catch (UtilizadorExisteException e) {
            notificarObservers("UTILIZADOR_EXISTE");
        }
    }

    /**
     * Tenta autenticar o utilizador com base no email fornecido.
     * Caso o utilizador exista, muda para o menu de utilizador.
     *
     * @param email Email introduzido pelo utilizador
     */
    public void processarLoginUtilizador(String email) {
        try {
            gestor.login(email);
            notificarObservers("MENU_USER");
        } catch (UtilizadorNaoExisteException e) {
            notificarObservers("UTILIZADOR_NAO_EXISTE");
        }
    }
}
