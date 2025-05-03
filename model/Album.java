package model;
import java.io.Serializable;
import java.util.*;


public class Album implements Playable, Serializable {
    private static final long serialVersionUID = 1L;

    private String nome;
    private String artista;
    private List<Musica> musicas;
    private int indiceAtual;


    public Album() {
        this.nome = "";
        this.artista = "";
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
    }

    public Album(String nome, String artista, List<Musica> musicas) {
        this.nome = nome;
        this.artista = artista;
        this.musicas = musicas;
        this.indiceAtual = 0;
    }

    public Album (Album umAlbum){
        this.nome = umAlbum.getNome();
        this.artista=umAlbum.getArtista();
        this.musicas = umAlbum.getMusicas();
        this.indiceAtual = umAlbum.indiceAtual;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }


    public List<Musica> getMusicas() {
        List<Musica> res = new ArrayList<>();
        for(Musica m : this.musicas) {
            res.add(m.clone());
        }
        return res;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = new ArrayList<>();
        for(Musica m : musicas) this.musicas.add(m.clone());
        this.indiceAtual = 0;
    }
 

    public Album clone(){
        return new Album(this);
    }


    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Album a = (Album) o;
        return this.nome.equals(a.getNome()) && this.artista.equals(a.getArtista()) &&
               this.musicas.equals(a.getMusicas());
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("- ").append(this.nome).append(" | ").append(this.artista).append(" | [\n");
    
        for (Musica m : this.musicas) {
            sb.append(m.toString()).append("\n");
        }
    
        sb.append("]");
        return sb.toString();
    }
    
    

    // Métodos do Playable

    public void reproduzirNormal(Utilizador utilizador) {
        for (Musica musica : this.musicas) {
            musica.registarReproducao();  
            utilizador.getPlano().registarReproducao();
        }
        this.indiceAtual = 0;
    }

    public void reproduzirAleatorio(Utilizador utilizador) {
        List<Musica> musicasAleatorias = new ArrayList<>(this.musicas);
        Collections.shuffle(musicasAleatorias);
        for (Musica musica : musicasAleatorias) {
            musica.registarReproducao();
            utilizador.getPlano().registarReproducao();
        }
        this.indiceAtual = 0;
    }

    public void avancar(Utilizador utilizador) {
        if (!(utilizador.getPlano() instanceof Free) && utilizadorPossuiPlaylist(utilizador)) {
            if (indiceAtual < musicas.size() - 1) indiceAtual++;
        } else {
            System.out.println("⚠️ Não tem permissão para avançar nesta playlist.");
        }
    }
    
    public void retroceder(Utilizador utilizador) {
        if (!(utilizador.getPlano() instanceof Free) && utilizadorPossuiPlaylist(utilizador)) {
            if (indiceAtual > 0) indiceAtual--;
        } else {
            System.out.println("⚠️ Não tem permissão para retroceder nesta playlist.");
        }
    }
    
    private boolean utilizadorPossuiPlaylist(Utilizador utilizador) {
        for (Playlist p : utilizador.getPlaylistsPrivadas()) {
            if (p.getNome().equals(this.nome)) {
                return true;
            }
        }
        return false;
    }

    public Musica getMusicaAtual() {
        if (musicas.isEmpty()) return null;
        return musicas.get(indiceAtual);
    }

    


}


