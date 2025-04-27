import java.util.*;
import java.io.Serializable;

public class Dados implements Serializable {
    private Map<String, Utilizador> utilizadores;
    private Map<String, Album> albuns;
    private Map<String,Playlist> playlists;

    private static final String FICHEIRO_UTILIZADORES = "utilizadores.bin";
    private static final String FICHEIRO_ALBUNS = "albuns.bin";
    private static final String FICHEIRO_PLAYLISTS = "playlists.bin";

    public Dados() {
        Optional<Dados> dadosUtilizadores = DadosData.carregarDeFicheiroBinario(FICHEIRO_UTILIZADORES);
        Optional<Map<String, Album>> dadosAlbuns = DadosData.carregarDeFicheiroBinario(FICHEIRO_ALBUNS);
        Optional<Map<String, Playlist>> dadosPlaylists = DadosData.carregarDeFicheiroBinario(FICHEIRO_PLAYLISTS);

        if (dadosUtilizadores.isPresent()) {
            Dados d = dadosUtilizadores.get();
            this.utilizadores = d.getUtilizadorMap();
        } else {
            this.utilizadores = new HashMap<>();
        }
        this.playlists = dadosPlaylists.orElse(new HashMap<>());
        this.albuns = dadosAlbuns.orElse(new HashMap<>());
    }

    public Dados(Map<String, Utilizador> utilizadores, Map<String, Album> albuns, Map <String,Playlist> playlists) {
        this.utilizadores = utilizadores;
        this.albuns = albuns;
        this.playlists = playlists;
    }

    public Dados(Dados umGestor) {
        this.utilizadores = umGestor.getUtilizadorMap();
        this.albuns = umGestor.getAlbumMap();
        this.playlists = umGestor.getPlaylistMap();
    }

    // UTILIZADORES

    public void guardarUtilizadores() {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_UTILIZADORES, this);
    }

    public Map<String, Utilizador> getUtilizadorMap() {
        Map<String, Utilizador> res = new HashMap<>();
        for (Map.Entry<String, Utilizador> entry : this.utilizadores.entrySet()) {
            res.put(entry.getKey(), entry.getValue().clone());
        }
        return res;
    }

    public void setUtilizadorMap(Map<String, Utilizador> gestorUtilizador) {
        this.utilizadores = new HashMap<>();
        for (Map.Entry<String, Utilizador> entry : gestorUtilizador.entrySet()) {
            this.utilizadores.put(entry.getKey(), entry.getValue().clone());
        }
    }

    public boolean existeUtilizador(String email) {
        return utilizadores.containsKey(email);
    }

    public void adicionarUtilizador(Utilizador u) {
        String email = u.getEmail();
        if (existeUtilizador(email)) {
            throw new IllegalArgumentException("Já existe um utilizador com esse email.");
        }
        this.utilizadores.put(email, u.clone());
    }

    public void criarUtilizador(String nome, String email, String morada, PlanoSubscricao plano) {
        if (existeUtilizador(email)) {
            throw new IllegalArgumentException("Já existe um utilizador com esse email.");
        }
        Utilizador u = new Utilizador(nome, email, morada, plano);
        adicionarUtilizador(u);
        guardarUtilizadores();
    }


    public void listarUtilizadores() {
        if (utilizadores.isEmpty()) {
            System.out.println("ℹ️ Nenhum utilizador registado.");
            return;
        }

        System.out.println("\n📋 Lista de utilizadores registados:");
        for (Utilizador u : utilizadores.values()) {
            System.out.println("- " + u.getNome() + " | " + u.getEmail() + " | " + u.getPlano());
        }
    }


 
    public boolean podeUtilizadorCriarPlaylist(String email) {

       if (!existeUtilizador(email)) {
            return false;
        }
        Utilizador utilizador = utilizadores.get(email);

        return utilizador.podeCriarPlaylist();
    }

    // ALBUNS

    public void guardarAlbuns() {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_ALBUNS, this.albuns);
    }

    public Map<String, Album> getAlbumMap() {
        Map<String, Album> res = new HashMap<>();
        for (Map.Entry<String, Album> entry : this.albuns.entrySet()) {
            res.put(entry.getKey(), entry.getValue().clone());
        }
        return res;
    }

    public void setAlbumMap(Map<String, Album> albumMap) {
        this.albuns = new HashMap<>();
        for (Map.Entry<String, Album> entry : albumMap.entrySet()) {
            this.albuns.put(entry.getKey(), entry.getValue().clone());
        }
    }

    public void adicionarAlbum(Album a) {
        String nome = a.getNome();
        if (this.albuns.containsKey(nome)) {
            throw new IllegalArgumentException("Já existe um álbum com esse nome.");
        }
        this.albuns.put(nome, a.clone());
    }

    public void criarAlbum(String nome, String artista, List<Musica> musicas) {
        if (albuns.containsKey(nome)) {
            throw new IllegalArgumentException("Já existe um álbum com esse nome.");
        }
        Album album = new Album(nome, artista, musicas);
        adicionarAlbum(album);
        guardarAlbuns();
    }

    public void listarAlbuns() {
        if (albuns.isEmpty()) {
            System.out.println("ℹ️ Nenhum álbum registado.");
            return;
        }

        System.out.println("\n📋 Lista de álbuns registados:");
        for (Album a : albuns.values()) {
            System.out.println("- " + a.getNome() + " | " + a.getArtista() + " | " + a.getMusicas());
        }
    }

    public Album procurarAlbum(String nome) {
        return albuns.get(nome);
    }

    public void removerAlbum(String nome) {
        albuns.remove(nome);
    }

    //MUSICAS
    public Musica criarMusica(List<String> dadosMusica) {
        if (dadosMusica.size() != 7) {
            throw new IllegalArgumentException("Dados incompletos para criar uma música.");
        }
    
        return new Musica(
            dadosMusica.get(0), // título
            dadosMusica.get(1), // artista
            dadosMusica.get(2), // editora
            dadosMusica.get(3), // letra
            dadosMusica.get(4), // notas
            dadosMusica.get(5), // género
            Double.parseDouble(dadosMusica.get(6)) // duração
        );
    }

    //PLAYLISTS
    public void guardarPlaylists() {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_PLAYLISTS, this.playlists);
    }

    public Map<String, Playlist> getPlaylistMap() {
        Map<String, Playlist> res = new HashMap<>();
        for (Map.Entry<String, Playlist> entry : this.playlists.entrySet()) {
            res.put(entry.getKey(), entry.getValue().clone());
        }
        return res;
    }

    public void setPlaylistMap(Map<String, Playlist> playlistMap) {
        this.playlists = new HashMap<>();
        for (Map.Entry<String, Playlist> entry : playlistMap.entrySet()) {
            this.playlists.put(entry.getKey(), entry.getValue().clone());
        }
    }

    public Musica procurarMusica(String nomeAlbum, String nomeMusica) {
        Album album = albuns.get(nomeAlbum);
        if (album == null) {
            throw new IllegalArgumentException("Álbum não encontrado: " + nomeAlbum);
        }

        for (Musica m : album.getMusicas()) {
            if (m.getNome().equalsIgnoreCase(nomeMusica)) {
                return m.clone(); // devolvemos clone para manter encapsulamento
            }
        }

        throw new IllegalArgumentException("Música não encontrada: " + nomeMusica + " no álbum " + nomeAlbum);
    }
    
    public void criarPlaylist(String nome, List<Musica> musicas, String email) {
        if (playlists.containsKey(nome)) {
            throw new IllegalArgumentException("Já existe uma playlist com esse nome.");
        }
    
        Playlist playlist = new Playlist(nome, musicas);
    
        // Guarda no sistema geral
        playlists.put(nome, playlist);
    
        // Guarda no utilizador
        Utilizador utilizador = utilizadores.get(email);
        if (utilizador != null) {
            utilizador.adicionarPlaylist(playlist);
        } else {
            throw new IllegalArgumentException("Utilizador não encontrado.");
        }
    
        guardarPlaylists();
        guardarUtilizadores(); // já que alteraste o utilizador
    }
    
    public void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("ℹ️ Nenhuma playlist criada.");
            return;
        }
    
        System.out.println("\n📋 Lista de playlists:");
        for (Playlist p : playlists.values()) {
            System.out.println("- " + p.getNome() + " (" + p.getMusicas().size() + " músicas)");
        }
    }
    
    public void listarPlaylistsPrivadas(String email) {
        Utilizador utilizador = utilizadores.get(email);
        
        if (utilizador == null) {
            System.out.println("❌ Utilizador não encontrado.");
            return;
        }
    
        List<Playlist> playlistsPrivadas = utilizador.getPlaylistsPrivadas(); // método que deves ter no Utilizador
        if (playlistsPrivadas.isEmpty()) {
            System.out.println("ℹ️ O utilizador não tem playlists privadas.");
            return;
        }
    
        System.out.println("\n📋 Playlists privadas de " + utilizador.getNome() + ":");
        for (Playlist p : playlistsPrivadas) {
            System.out.println("- " + p.getNome() + " (" + p.getMusicas().size() + " músicas)");
        }
    }
    
}
