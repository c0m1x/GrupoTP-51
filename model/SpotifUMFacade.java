import java.util.*;
public class SpotifUMFacade {
    private static final String FICHEIRO_UTILIZADORES = "utilizadores.bin";

    private Utilizador utilizadorAtual;
    private Album albumAtual;
    private Playlist playlistAtual;
    private Dados dados;

    public SpotifUMFacade() {
        this.dados = carregarDados();
        this.utilizadorAtual = null;
        this.albumAtual = null;
        this.playlistAtual = null;
    }

    private Dados carregarDados() {
        Optional<Dados> dadosOptional = DadosData.carregarDeFicheiroBinario(FICHEIRO_UTILIZADORES);
        return dadosOptional.orElseGet(Dados::new); // Se não existir, cria novo
    }

    private void guardarDados() {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_UTILIZADORES, this.dados);
    }

    public void login(String email) {
        Map<String, Utilizador> utilizadores = dados.getUtilizadorMap();
        if (utilizadores.containsKey(email)) {
            this.utilizadorAtual = utilizadores.get(email);
            this.albumAtual = null;
            this.playlistAtual = null;
        } else {
            throw new IllegalArgumentException("Utilizador não encontrado.");
        }
    }

    public void logout() {
        this.utilizadorAtual = null;
        this.albumAtual = null;
        this.playlistAtual = null;
    }

    public boolean isSessaoAtiva() {
        return this.utilizadorAtual != null;
    }

    public Utilizador getUtilizadorAtual() {
        return this.utilizadorAtual;
    }

    public Album getAlbumAtual() {
        return albumAtual;
    }

    public void setAlbumAtual(Album album) {
        this.albumAtual = album;
    }

    public Playlist getPlaylistAtual() {
        return playlistAtual;
    }

    public void setPlaylistAtual(Playlist playlist) {
        this.playlistAtual = playlist;
    }

    public void adicionarUtilizador(Utilizador u) {
        dados.adicionarUtilizador(u);
        guardarDados(); // guardar após alteração
    }

    public void listarUtilizadores() {
        dados.listarUtilizadores();
    }

    public void adicionarAlbum(Album album) {
        dados.adicionarAlbum(album);
        guardarDados(); // exemplo se também quiseres guardar álbuns
    }

}