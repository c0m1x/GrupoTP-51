package exceptions;

/**
 * Exceção lançada quando se tenta criar um utilizador que já existe.
 */
public class UtilizadorExisteException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar criar um utilizador já existente.
     */
    public UtilizadorExisteException(String mensagem) {
        super(mensagem);
    }
}
