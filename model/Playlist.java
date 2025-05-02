package model;
import java.io.Serializable;
import java.util.*;

public class Playlist implements Playable, Serializable{
    private String nome;
    private List <Musica> musicas;

    public Playlist() {
        this.nome = "";
        this.musicas = new ArrayList<>();
    }

    public Playlist(String nome, List<Musica> musicas) {
        this.nome = nome;
        this.musicas = musicas;
    }

    public Playlist ( Playlist umPlaylist){
        this.nome = umPlaylist.getNome();
        this.musicas = umPlaylist.getMusicas();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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
        for(Musica m : musicas) {
            this.musicas.add(m.clone());
        }
    }

    public void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    public Playlist clone(){
        return new Playlist(this);
    }

    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Playlist p = (Playlist) o;
        return this.nome.equals(p.getNome()) &&
               this.musicas.equals(p.getMusicas());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome da Playlist: ").append(this.nome).append("\n");
        sb.append(this.musicas.toString());
        return sb.toString();
    }

    public void reproduzirNormal(Utilizador utilizador) {
        for (Musica musica : this.musicas) {
            // Fazer alguma cena com a musica aqui depois (tipo o historico) 
            musica.registarReproducao();   
            utilizador.getPlano().registarReproducao();
        }
    }
    
    public void reproduzirAleatorio(Utilizador utilizador) {
        List<Musica> musicasAleatorias = new ArrayList<>(this.musicas);
        Collections.shuffle(musicasAleatorias);
    
        for (Musica musica : musicasAleatorias) {
            // Fazer alguma cena com a musica aqui depois (tipo o historico)
            musica.registarReproducao();
            utilizador.getPlano().registarReproducao();
        }
    }

}

