
import java.util.*;
import model.Album;

public class GestorAlbum {
    private Map<String, Album> albuns;

    public GestorAlbum() {
        this.albuns = new HashMap<>();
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

    public void removerAlbum(String nome){
        if (albuns.containsKey(nome)) {
            albuns.remove(nome);
        }
    }


}

/* public void listarMusicasDeAlbum(String nomeAlbum) {
        Album album = albuns.get(nomeAlbum);
        if (album != null) {
            System.out.println("Músicas do álbum " + nomeAlbum + ":");
            List<Musica> musicas = album.getMusicas();
            for (Musica musica : musicas) {
                System.out.println(musica);
            }
        } else {
            System.out.println("Álbum não encontrado!");
        }
    }
} */
