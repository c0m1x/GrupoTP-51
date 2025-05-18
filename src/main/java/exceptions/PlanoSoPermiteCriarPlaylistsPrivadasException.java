package exceptions;

/**
 * Exceção lançada quando o plano do utilizador permite criar apenas playlists privadas.
 */
public class PlanoSoPermiteCriarPlaylistsPrivadasException extends Exception {

    /**
     * Construtor da exceção que recebe uma mensagem descritiva.
     *
     * @param mensagem Mensagem que descreve o erro ocorrido ao tentar criar uma playlist pública.
     */
    public PlanoSoPermiteCriarPlaylistsPrivadasException(String mensagem) {
        super(mensagem);
    }
}

