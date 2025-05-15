package controller;

import java.util.*;
import Data.*;
import model.*;
import observer.*;
import view.AdminView;
import view.UserView;
import exceptions.*;


public class Controller extends ObservableM implements ObserverM {
    private SpotifUMFacade gestor;
    private ControllerAdmin adminController;
    private ControllerUser userController;

    public Controller(SpotifUMFacade modelo) {
        this.gestor = modelo;
        this.gestor.adicionarObserver(this); //Observa o modelo
        this.adminController = new ControllerAdmin(gestor);
        this.userController = new ControllerUser(gestor);
    }

    public void iniciarViewAdmin() {
        boolean viewIniciada = false;
        if(!viewIniciada){
            AdminView view = new AdminView(adminController);
            view.correrMenu();
            viewIniciada = true;
        }
    }

    public void iniciarViewUser() {
        boolean viewIniciada = false;
        if(!viewIniciada){
            UserView view = new UserView(userController);
            view.correrMenu();
            viewIniciada = true;
        }
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("MAIN:")) {
            this.notificarObservers(msg.substring(5));
        }
    }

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
            default -> new Free(); // Nunca deve acontecer se a validação for correta
        };
        try {
            gestor.criarUtilizador(nome, email, morada, plano);
        } catch (UtilizadorExisteException e) {
            notificarObservers("UTILIZADOR_EXISTE");
        }
    }
    
    public void processarLoginUtilizador(String email) {
        try {
            gestor.login(email);
            notificarObservers("MENU_USER"); 
        } catch (UtilizadorNaoExisteException e) {
            notificarObservers("UTILIZADOR_NAO_EXISTE");
        }
    }
    
}
