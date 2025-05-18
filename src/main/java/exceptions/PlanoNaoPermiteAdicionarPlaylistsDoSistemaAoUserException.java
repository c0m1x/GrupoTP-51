package exceptions;

/**
 * Exceção lançada quando o plano do utilizador não permite adicionar playlists do sistema.
 */
public class PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar adicionar uma playlist do sistema ao utilizador.
     */
    public PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException(String mensagem) {
        super(mensagem);
    }
}
