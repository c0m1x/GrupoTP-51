package model;

import java.util.ArrayList;
import java.util.List;

import exceptions.AlbumExisteException;
import exceptions.PlaylistErroException;

import java.io.Serializable;

public class Biblioteca implements Serializable {
    private List<Playlist> playlists;
    private List<Album> albuns;
    private PlaylistFavoritos favoritos;

    public Biblioteca() {
        this.playlists = new ArrayList<>();
        this.albuns = new ArrayList<>();
        this.favoritos = new PlaylistFavoritos();
    }

    public Biblioteca(Biblioteca outra) {
        this.playlists = new ArrayList<>();
        for (Playlist p : outra.playlists) {
            this.playlists.add(p.clone());
        }
        this.albuns = new ArrayList<>();
        for (Album a : outra.albuns) {
            this.albuns.add(a.clone());
        }
        this.favoritos = outra.favoritos.clone();
    }

    public List<Playlist> getPlaylists() {
        List<Playlist> res = new ArrayList<>();
        for (Playlist p : playlists) res.add(p.clone());
        return res;
    }

    public List<Album> getAlbuns() {
        List<Album> res = new ArrayList<>();
        for (Album a : albuns) res.add(a.clone());
        return res;
    }

    public PlaylistFavoritos getFavoritos() {
        return favoritos.clone();
    }

    public void setFavoritos(PlaylistFavoritos favoritos) {
        if (favoritos != null) {
            this.favoritos = favoritos.clone();
        } else {
            this.favoritos = new PlaylistFavoritos();
        }
    }

    public void adicionarPlaylist(Playlist p) throws PlaylistErroException{
        for (Playlist existente : this.playlists) {
            if (existente.getNome().equals(p.getNome())) {
                throw new PlaylistErroException ("Playlist já existe na biblioteca.");
            }
        }
        this.playlists.add(p.clone());
    }

    public void adicionarAlbum(Album a) throws AlbumExisteException{
        for (Album existente : this.albuns) {
            if (existente.getNome().equals(a.getNome())) {
                throw new AlbumExisteException ("Álbum já existe na biblioteca.");
            }
        }
        this.albuns.add(a.clone());
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Biblioteca biblioteca = (Biblioteca) o;
        
        if (!playlists.equals(biblioteca.playlists)) return false;
        if (!albuns.equals(biblioteca.albuns)) return false;
        return favoritos.equals(biblioteca.favoritos);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Biblioteca:\n");
        sb.append("Playlists: ").append(playlists.size()).append("\n");
        sb.append("Álbuns: ").append(albuns.size()).append("\n");
        return sb.toString();
    }

    public Biblioteca clone() {
        return new Biblioteca(this);
    }
}
