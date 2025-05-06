package exceptions;

public class PlaylistNaoExisteException extends Exception{
    public PlaylistNaoExisteException(String mensagem) {
        super(mensagem);
    }
}