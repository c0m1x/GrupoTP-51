import java.util.*;

public class GestorLogin {
    private Utilizador utilizadorAtual;

    public void login(String email, GestorUtilizador gestorUtilizador) throws IllegalArgumentException {
        Map<String, Utilizador> utilizadores = gestorUtilizador.getGestorUtilizador();
        if (utilizadores.containsKey(email)) {
            this.utilizadorAtual = utilizadores.get(email);
        } else {
            throw new IllegalArgumentException("Utilizador não encontrado.");
        }
    }

    public Utilizador getUtilizadorAtual() {
        return this.utilizadorAtual;
    }

    public void logout() {
        this.utilizadorAtual = null;
    }

    public boolean isSessaoAtiva() {
        return this.utilizadorAtual != null;
    }
}
