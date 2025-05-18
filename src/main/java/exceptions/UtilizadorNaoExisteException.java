package exceptions;

/**
 * Exceção lançada quando se tenta aceder a um utilizador que não existe.
 */
public class UtilizadorNaoExisteException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar aceder ao utilizador inexistente.
     */
    public UtilizadorNaoExisteException(String mensagem) {
        super(mensagem);
    }
}
