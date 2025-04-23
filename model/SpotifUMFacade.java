import java.util.*;

public class SpotifUMFacade {
    private static final String FICHEIRO_UTILIZADORES = "utilizadores.bin";
    private static final String FICHEIRO_ALBUNS = "albuns.bin";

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
        Optional<Dados> utilizadoresOptional = DadosData.carregarDeFicheiroBinario(FICHEIRO_UTILIZADORES);
        Optional<Dados> albunsOptional = DadosData.carregarDeFicheiroBinario(FICHEIRO_ALBUNS);

        Dados dados = utilizadoresOptional.orElseGet(Dados::new);

        // Se carregar os álbuns separadamente, mescla com o objeto dados
        albunsOptional.ifPresent(dadosAlbuns -> {
            Map<String, Album> albuns = dadosAlbuns.getAlbumMap();
            for (Map.Entry<String, Album> entry : albuns.entrySet()) {
                dados.adicionarAlbum(entry.getValue());
            }
        });

        return dados;
    }

    private void guardarDados() {
        // Guardar utilizadores
        Dados dadosUtilizadores = new Dados();
        dadosUtilizadores.setUtilizadorMap(this.dados.getUtilizadorMap());
        DadosData.guardarEmFicheiroBinario(FICHEIRO_UTILIZADORES, dadosUtilizadores);

        // Guardar álbuns
        Dados dadosAlbuns = new Dados();
        dadosAlbuns.setAlbumMap(this.dados.getAlbumMap());
        DadosData.guardarEmFicheiroBinario(FICHEIRO_ALBUNS, dadosAlbuns);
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
        guardarDados();
    }

    public void listarUtilizadores() {
        dados.listarUtilizadores();
    }

    public void adicionarAlbum(Album album) {
        dados.adicionarAlbum(album);
        guardarDados(); // salvar também os álbuns
    }

}