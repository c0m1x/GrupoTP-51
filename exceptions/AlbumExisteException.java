package exceptions;

public class AlbumExisteException extends Exception {
    public AlbumExisteException(String mensagem) {
        super(mensagem);
    }
}