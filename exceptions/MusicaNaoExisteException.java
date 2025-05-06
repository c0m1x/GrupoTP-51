package exceptions;

public class MusicaNaoExisteException extends Exception {
    public MusicaNaoExisteException(String mensagem) {
        super(mensagem);
    }
}