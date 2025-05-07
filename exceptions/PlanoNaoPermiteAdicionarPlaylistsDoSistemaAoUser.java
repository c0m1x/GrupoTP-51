package exceptions;

public class PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUser extends Exception{
    public PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUser(String mensagem) {
        super(mensagem);
    }
}
