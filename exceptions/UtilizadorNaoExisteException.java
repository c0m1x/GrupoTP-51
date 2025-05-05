package exceptions;

public class UtilizadorNaoExisteException extends Exception{
    public UtilizadorNaoExisteException(String mensagem) {
        super(mensagem);
    }
}
