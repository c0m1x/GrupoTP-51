import java.util.*;

public class Album {
    private String nome;
    private List <Musica> musicas;

    public Album() {
        this.nome = "";
        this.musicas = new ArrayList<>();
    }

    public Album(String nome, List<Musica> musicas) {
        this.nome = nome;
        this.musicas = musicas;
    }

    public Album (Album umAlbum){
        this.nome = getNome();
        this.musicas = getMusicas();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = musicas;
    }

    
}


