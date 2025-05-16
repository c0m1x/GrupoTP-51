package exceptions;

public class PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException extends Exception{
    public PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException(String mensagem) {
        super(mensagem);
    }
}
