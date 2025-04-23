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
    

    public void guardarUtilizadores() {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_UTILIZADORES, this);
    }
    
    public void guardarAlbuns() {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_ALBUNS, this.albuns);
    }
    
    

    public Dados(Map<String, Utilizador> utilizadores, Map<String, Album> albuns) {
        this.utilizadores = utilizadores;
        this.albuns = albuns; 
    }

    public Dados(Dados umGestor) {
        this.utilizadores = umGestor.getUtilizadorMap();
        this.albuns = umGestor.getAlbumMap();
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

    public static boolean validarEmail(String email) {
        if (email == null || email.isBlank()) return false;

        String[] partes = email.split("@");
        if (partes.length != 2) return false;

        String antesDoArroba = partes[0];
        String depoisDoArroba = partes[1];

        if (antesDoArroba.isBlank() || depoisDoArroba.isBlank()) return false;
        if (!depoisDoArroba.contains(".")) return false;

        String[] dominioPartes = depoisDoArroba.split("\\.");
        if (dominioPartes.length < 2) return false;

        for (String parte : dominioPartes) {
            if (parte.isBlank()) return false;
        }

        return true;
    }

    public boolean existeUtilizador(String email) {
        return utilizadores.containsKey(email);
    }

    public void adicionarUtilizador(Utilizador u) {
        String email = u.getEmail();
        if (!validarEmail(email)) {
            throw new IllegalArgumentException("❌ Email inválido. Tente novamente.");
        }
        if (this.utilizadores.containsKey(email)) {
            throw new IllegalArgumentException("Já existe um utilizador com esse email.");
        }
        this.utilizadores.put(email, u.clone());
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

    public void adicionarAlbum(Album album) {
        if (album != null && !albuns.containsKey(album.getNome())) {
            albuns.put(album.getNome(), album.clone());
        }
    }

    public Album procurarAlbum(String nome) {
        return albuns.get(nome);
    }

    public void adicionarMusicasAoAlbum(String nomeAlbum, Musica musica) {
        Album album = albuns.get(nomeAlbum);
        if (album != null && musica != null) {
            album.getMusicas().add(musica.clone());
        }
    }

    public void removerAlbum(String nome) {
        albuns.remove(nome);
    }
}
