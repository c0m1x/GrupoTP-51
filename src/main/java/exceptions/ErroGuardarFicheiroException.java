package exceptions;

/**
 * Exceção lançada quando ocorre um erro ao guardar um ficheiro.
 */
public class ErroGuardarFicheiroException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar guardar o ficheiro.
     */
    public ErroGuardarFicheiroException(String mensagem) {
        super(mensagem);
    }
}

