package exceptions;

/**
 * Exceção genérica lançada quando ocorre um erro relacionado a playlists.
 */
public class PlaylistErroException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido na operação com playlists.
     */
    public PlaylistErroException(String mensagem) {
        super(mensagem);
    }
}
