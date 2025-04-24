import java.util.*;

public class SpotifUMFacade {

    private String emailUtilizadorAtual;
    private String nomeAlbumAtual;
    private String nomePlaylistAtual;
    private Dados dados;

    public SpotifUMFacade() {
        this.dados = new Dados();
        this.emailUtilizadorAtual = null;
        this.nomeAlbumAtual = null;
        this.nomePlaylistAtual = null;
    }


    public void login(String email) {
        if (dados.existeUtilizador(email)) {
            this.emailUtilizadorAtual = email;
            this.nomeAlbumAtual = null;
            this.nomePlaylistAtual = null;
        } else {
            throw new IllegalArgumentException("Utilizador não encontrado.");
        }
    }

    public void logout() {
        this.emailUtilizadorAtual = null;
        this.nomeAlbumAtual = null;
        this.nomePlaylistAtual = null;
    }

    public boolean isSessaoAtiva() {
        return this.emailUtilizadorAtual != null;
    }

    public String getEmailUtilizadorAtual() {
        return this.emailUtilizadorAtual;
    }

    public void adicionarUtilizador(String nome, String email, String morada, PlanoSubscricao plano) {
        Utilizador u = new Utilizador(nome, email, morada, plano);
        dados.adicionarUtilizador(u);
        //AQUI É SUPOSTO SER GUARDARUTILIZADOR?
        dados.guardarUtilizadores();
    }

    public void listarUtilizadores() {
        dados.listarUtilizadores();
    }

    public void listarAlbuns() {
        dados.listarAlbuns();
    }
    
    public void adicionarAlbum(String nome, String artista, List<Musica> musicas) {
        Album album = new Album(nome, artista, musicas);
        dados.adicionarAlbum(album);
        dados.guardarAlbuns();
    }
    
    
}

