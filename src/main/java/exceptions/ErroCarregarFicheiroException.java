package exceptions;

/**
 * Exceção lançada quando ocorre um erro ao carregar um ficheiro.
 */
public class ErroCarregarFicheiroException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar carregar o ficheiro.
     */
    public ErroCarregarFicheiroException(String mensagem) {
        super(mensagem);
    }
}
