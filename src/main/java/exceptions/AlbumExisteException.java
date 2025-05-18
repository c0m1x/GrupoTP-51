package exceptions;

/**
 * Exceção lançada quando se tenta criar um álbum que já existe.
 */
public class AlbumExisteException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido.
     */
    public AlbumExisteException(String mensagem) {
        super(mensagem);
    }
}
