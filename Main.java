import controller.*;
import model.*;
import view.*;

public class Main {
    public static void main(String[] args) {
        try {
            SpotifUMFacade modelo = new SpotifUMFacade();
            Controller controlador = new Controller(modelo);
            MainView vista = new MainView(controlador);

            // Iniciar a aplicação a partir da view
            vista.correrMenu();
        } catch (Exception e) {
            System.out.println("Erro fatal: " + e.getMessage() + " [" + e + "]");
        }
    }
}
