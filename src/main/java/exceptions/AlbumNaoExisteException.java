package exceptions;

/**
 * Exceção lançada quando se tenta aceder a um álbum que não existe.
 */
public class AlbumNaoExisteException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido.
     */
    public AlbumNaoExisteException(String mensagem) {
        super(mensagem);
    }
}
