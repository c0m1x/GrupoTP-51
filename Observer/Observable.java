// Observable.java
import java.util.ArrayList;
import java.util.List;

public class Observable {
    private final List<Observer> observers = new ArrayList<>();

    public void adicionarObserver(Observer obs) {
        observers.add(obs);
    }

    public void removerObserver(Observer obs) {
        observers.remove(obs);
    }

    public void notificarObservers(String evento, Object dados) {
        for (Observer obs : observers) {
            obs.update(evento, dados);
        }
    }
}