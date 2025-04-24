import java.util.*;

public class SpotifUMFacade {

    private String emailUtilizadorAtual;
    private String nomePlaylistAtual;
    private Dados dados;

    public SpotifUMFacade() {
        this.dados = new Dados();
        this.emailUtilizadorAtual = null;
        this.nomePlaylistAtual = null;
    }

    public void login(String email) {
        if (dados.existeUtilizador(email)) {
            this.emailUtilizadorAtual = email;
            this.nomePlaylistAtual = null;
        } else {
            throw new IllegalArgumentException("Utilizador não encontrado.");
        }
    }

    public void logout() {
        this.emailUtilizadorAtual = null;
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
        dados.guardarUtilizadores();
    }

    public void listarUtilizadores() {
        dados.listarUtilizadores();
    }

    public void criarAlbum(String nome, String artista, List<Musica> musicas) {
        dados.criarAlbum(nome, artista, musicas);
    }

    public void listarAlbuns() {
        dados.listarAlbuns();
    }
}
