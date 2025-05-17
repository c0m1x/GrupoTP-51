package exceptions;

public class AlbumNaoExisteException extends Exception{
    public AlbumNaoExisteException(String mensagem) {
        super(mensagem);
    }
}