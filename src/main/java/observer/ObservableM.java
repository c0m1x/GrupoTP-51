package observer;

import java.util.ArrayList;
import java.util.List;

public class ObservableM {
    private final List<ObserverM> observers = new ArrayList<>();

    /**
     * Adiciona um observer à lista de observers.
     *
     * @param obs Observer a ser adicionado.
     */
    public void adicionarObserver(ObserverM obs) {
        observers.add(obs);
    }

    /**
     * Remove um observer da lista de observers.
     *
     * @param obs Observer a ser removido.
     */
    public void removerObserver(ObserverM obs) {
        observers.remove(obs);
    }

    /**
     * Notifica todos os observers com o valor fornecido.
     *
     * @param value Valor a ser enviado para os observers na notificação.
     */
    public void notificarObservers(Object value) {
        this.observers.forEach(o -> o.update(this, value));
    }
}
