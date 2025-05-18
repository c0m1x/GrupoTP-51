package exceptions;

/**
 * Exceção lançada quando se tenta aceder a uma música que não existe.
 */
public class MusicaNaoExisteException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar aceder à música.
     */
    public MusicaNaoExisteException(String mensagem) {
        super(mensagem);
    }
}
