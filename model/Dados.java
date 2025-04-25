import java.util.*;
import java.io.Serializable;

public class Dados implements Serializable {
    private Map<String, Utilizador> utilizadores;
    private Map<String, Album> albuns;

    private static final String FICHEIRO_UTILIZADORES = "utilizadores.bin";
    private static final String FICHEIRO_ALBUNS = "albuns.bin";

    public Dados() {
        Optional<Dados> dadosUtilizadores = DadosData.carregarDeFicheiroBinario(FICHEIRO_UTILIZADORES);
        Optional<Map<String, Album>> dadosAlbuns = DadosData.carregarDeFicheiroBinario(FICHEIRO_ALBUNS);

        if (dadosUtilizadores.isPresent()) {
            Dados d = dadosUtilizadores.get();
            this.utilizadores = d.getUtilizadorMap();
        } else {
            this.utilizadores = new HashMap<>();
        }

        this.albuns = dadosAlbuns.orElse(new HashMap<>());
    }

    public Dados(Map<String, Utilizador> utilizadores, Map<String, Album> albuns) {
        this.utilizadores = utilizadores;
        this.albuns = albuns;
    }

    public Dados(Dados umGestor) {
        this.utilizadores = umGestor.getUtilizadorMap();
        this.albuns = umGestor.getAlbumMap();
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
    
    
}
