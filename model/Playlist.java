package model;
import java.io.Serializable;
import java.util.*;

public class Playlist implements Playable, Serializable{
    private String nome;
    private List <Musica> musicas;
    private int indiceAtual;

    public Playlist() {
        this.nome = "";
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
    }

    public Playlist(String nome, List<Musica> musicas) {
        this.nome = nome;
        this.musicas = musicas;
        this.indiceAtual = 0;
    }

    public Playlist ( Playlist umPlaylist){
        this.nome = umPlaylist.getNome();
        this.musicas = umPlaylist.getMusicas();
        this.indiceAtual = umPlaylist.indiceAtual;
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
        for(Musica m : musicas) this.musicas.add(m.clone());
        this.indiceAtual = 0;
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
        if (!utilizador.isFree() && utilizadorPossuiPlaylist(utilizador)) {
            if (indiceAtual < musicas.size() - 1) {
                indiceAtual++;
            }
        } else {
            System.out.println("⚠️ Não tem permissão para avançar nesta playlist.");
        }
    }
    
    public void retroceder(Utilizador utilizador) {
        if (!utilizador.isFree() && utilizadorPossuiPlaylist(utilizador)) {
            if (indiceAtual > 0) {
                indiceAtual--;
            }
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

