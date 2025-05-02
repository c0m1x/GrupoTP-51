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

    public void notificarObservers(Object value) {
        this.observers.forEach(o -> o.update(this, value));
    }
}