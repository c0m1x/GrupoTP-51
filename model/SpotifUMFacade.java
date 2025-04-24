import java.util.*;


public class SpotifUMFacade {

    private String emailUtilizadorAtual;
    private String nomeAlbumAtual;
    private String artistaAlbumAtual;
    private List<Musica> musicasAtual;
    private String nomePlaylistAtual;
    private Dados dados;

    public SpotifUMFacade() {
        this.dados = new Dados();
        this.emailUtilizadorAtual = null;
        this.nomeAlbumAtual = null;
        this.artistaAlbumAtual = null;
        this.musicasAtual = null;
        this.nomePlaylistAtual = null;
    }

    public void login(String email) {
        if (dados.existeUtilizador(email)) {
            this.emailUtilizadorAtual = email;
            this.nomeAlbumAtual = null;
            this.artistaAlbumAtual = null;
            this.musicasAtual = null;
            this.nomePlaylistAtual = null;
        } else {
            throw new IllegalArgumentException("Utilizador não encontrado.");
        }
    }

    public void logout() {
        this.emailUtilizadorAtual = null;
        this.nomeAlbumAtual = null;
        this.artistaAlbumAtual = null;
        this.musicasAtual = null;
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

    public void iniciarCriacaoAlbum(String nome, String artista) {
        if (dados.procurarAlbum(nome) != null) {
            throw new IllegalArgumentException("Já existe um álbum com esse nome.");
        }
        this.nomeAlbumAtual = nome;
        this.artistaAlbumAtual = artista;
        this.musicasAtual = new ArrayList<>();
    }

    public void adicionarMusicaAoAlbum(String titulo, String artista, String editora, String letra, String notas, String genero, double duracao) {
        if (nomeAlbumAtual == null || musicasAtual == null) {
            throw new IllegalStateException("Criação de álbum ainda não iniciada.");
        }
        Musica m = new Musica(titulo, artista, editora, letra, notas, genero, duracao);
        musicasAtual.add(m);
    }

    public void finalizarCriacaoAlbum() {
        if (nomeAlbumAtual == null || artistaAlbumAtual == null || musicasAtual == null) {
            throw new IllegalStateException("Criação de álbum ainda não iniciada.");
        }
        Album a = new Album(nomeAlbumAtual, artistaAlbumAtual, new ArrayList<>(musicasAtual));
        dados.adicionarAlbum(a);
        dados.guardarAlbuns();
        nomeAlbumAtual = null;
        artistaAlbumAtual = null;
        musicasAtual = null;
    }

    public void listarAlbuns() {
        dados.listarAlbuns();
    }
}