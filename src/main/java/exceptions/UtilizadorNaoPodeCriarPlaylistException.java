package exceptions;

/**
 * Exceção lançada quando um utilizador não tem permissão para criar uma playlist.
 */
public class UtilizadorNaoPodeCriarPlaylistException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o motivo pelo qual o utilizador não pode criar a playlist.
     */
    public UtilizadorNaoPodeCriarPlaylistException(String mensagem) {
        super(mensagem);
    }
}
