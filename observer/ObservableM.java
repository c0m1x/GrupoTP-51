package observer;
import java.util.ArrayList;
import java.util.List;

public class ObservableM {
    private final List<ObserverM> observers = new ArrayList<>();

    public void adicionarObserver(ObserverM obs) {
        observers.add(obs);
    }

    public void removerObserver(ObserverM obs) {
        observers.remove(obs);
    }

    public void notificarObservers(Object value) {
        this.observers.forEach(o -> o.update(this, value));
    }
}