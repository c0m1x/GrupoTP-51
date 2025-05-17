package app;

import controller.*;
import model.*;
import view.*;


public class Main {
    public static void main(String[] args) {
        try {
            SpotifUMFacade model = new SpotifUMFacade();
            Controller controlador = new Controller(model);
            MainView vista = new MainView(controlador);

            vista.correrMenu();
        } catch (Exception e) {
            System.out.println("Erro fatal: " + e.getMessage() + " [" + e + "]");
        }
    }
}

