package model;

import java.io.Serializable;
import java.util.*;

public class Playlist implements Playable, Serializable {

    private static final long serialVersionUID = 5944004978648334269L;

    private String nome;
    private List<Musica> musicas;
    private int indiceAtual;
    private boolean modoAleatorio;

    public Playlist() {
        this.nome = "";
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }
    

    public Playlist(String nome, List<Musica> musicas) {
        this.nome = nome;
        this.musicas = musicas;
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    public Playlist(Playlist umPlaylist) {
        this.nome = umPlaylist.getNome();
        this.musicas = umPlaylist.getMusicas();
        this.indiceAtual = umPlaylist.indiceAtual;
        this.modoAleatorio = umPlaylist.modoAleatorio;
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
        this.musicas = new ArrayList<>(musicas);
        this.indiceAtual = 0;
    }

    public void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    public void removerMusica(Musica musica) {
        this.musicas.removeIf(m -> m.equals(musica));
    }
    

    public Playlist clone() {
        return new Playlist(this);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Playlist p = (Playlist) o;
        return this.nome.equals(p.getNome()) && this.musicas.equals(p.musicas);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome da Playlist: ").append(this.nome).append("\n");
        sb.append(this.musicas.toString());
        return sb.toString();
    }

    // Métodos do Playable

    public void reproduzirNormal(Utilizador utilizador) {
        this.indiceAtual = 0;
        this.modoAleatorio = false;

        for (Musica musica : musicas) {
            musica.registarReproducao();
            utilizador.getPlano().registarReproducao();
        }
    }

    public void reproduzirAleatorio(Utilizador utilizador) {
        if (getMusicas().isEmpty()) {
            System.out.println("⚠️ Não há músicas para reproduzir.");
            return;
        }
        this.modoAleatorio = true;
        this.indiceAtual = new Random().nextInt(musicas.size());
    
        Musica musica = musicas.get(indiceAtual);
        musica.registarReproducao();
        utilizador.getPlano().registarReproducao();
    }

    public void avancar(Utilizador utilizador) {
        
    
        if (!utilizador.isFree()) {
    
            if (!modoAleatorio && indiceAtual < musicas.size() - 1) {
                indiceAtual++;

            } else if (modoAleatorio) {
                Random rand = new Random();
                int novoIndice;
    
                do {
                    novoIndice = rand.nextInt(musicas.size());
                } while (novoIndice == indiceAtual && musicas.size() > 1);
            
                indiceAtual = novoIndice;
            }
        }
    }


    public void retroceder(Utilizador utilizador) {
        if (!utilizador.isFree() && utilizadorPossuiPlaylist(utilizador)) {
            if (!modoAleatorio && indiceAtual > 0) {
                indiceAtual--;
            }
        } else {
            System.out.println("⚠️ Não tem permissão para retroceder nesta playlist.");
        }
    }

    private boolean utilizadorPossuiPlaylist(Utilizador utilizador) {
        for (Playlist p : utilizador.getPlaylistsPrivadas()) {
            if (p.getNome().equals(this.nome)) return true;
        }
        return false;
    }

    public Musica getMusicaAtual() {
        if (musicas.isEmpty()) return null;
        return musicas.get(indiceAtual);
    }
}
