package exceptions;

/**
 * Exceção lançada quando se tenta aceder a uma playlist que não existe.
 */
public class PlaylistNaoExisteException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar aceder à playlist.
     */
    public PlaylistNaoExisteException(String mensagem) {
        super(mensagem);
    }
}
