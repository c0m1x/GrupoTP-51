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

    public void criarUtilizador(String nome, String email, String morada, PlanoSubscricao plano){
        dados.criarUtilizador(nome,email,morada,plano);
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
    
    public Musica criarMusica(List<String> dadosMusica) {
        return dados.criarMusica(dadosMusica);
    }

    public Musica procurarMusica(String nomeAlbum, String nomeMusica) {
        return dados.procurarMusica(nomeAlbum, nomeMusica);
    }
    
    public void criarPlaylist(String nome, List<Musica> musicas) {
        dados.criarPlaylist(nome, musicas);
    }
    
    public void listarPlaylists(){
        dados.listarPlaylists();
    }

    public boolean podeUtilizadorCriarPlaylist(String email) {
        return dados.podeUtilizadorCriarPlaylist(email);
    }
}
