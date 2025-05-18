package observer;

/**
 * Interface que define o método para receber notificações de um ObservableM.
 */
public interface ObserverM {

    /**
     * Método chamado para atualizar o observer com novos dados.
     *
     * @param source Objeto ObservableM que está a enviar a notificação.
     * @param dados Dados enviados na notificação.
     */
    void update(ObservableM source, Object dados);
}
