package model;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Utilizador implements Serializable {
    private String nome;
    private String email;
    private String morada;
    private PlanoSubscricao plano;
    private Biblioteca biblioteca;
    private List<Historico> historico;

    public Utilizador() {
        this.nome = "";
        this.email = "";
        this.morada = "";
        this.plano = null;
        this.biblioteca = new Biblioteca();
        this.historico = new ArrayList<>();
    }

    public Utilizador(String nome, String email, String morada, PlanoSubscricao plano) {
        this.nome = nome;
        this.email = email;
        this.morada = morada;
        this.plano = plano;
        this.biblioteca = new Biblioteca();
        this.historico = new ArrayList<>();
    }

    public Utilizador(Utilizador umUtilizador) {
        this.nome = umUtilizador.getNome();
        this.email = umUtilizador.getEmail();
        this.morada = umUtilizador.getMorada();
        this.plano = umUtilizador.getPlano();
        this.biblioteca = umUtilizador.getBiblioteca().clone();
        this.historico = new ArrayList<>();
        for (Historico h : umUtilizador.getHistorico()) {
            this.historico.add(h.clone());
        }
    }

    
    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getMorada() {
        return morada;
    }

    public PlanoSubscricao getPlano() {
        return plano;
    }

    public Biblioteca getBiblioteca() {
        return biblioteca.clone();
    }

    public List<Playlist> getPlaylistsPrivadas() {
        return biblioteca.getPlaylists();
    }

    public List<Album> getAlbunsPrivados() {
        return biblioteca.getAlbuns();
    }

    public List<Historico> getHistorico() {
        List<Historico> res = new ArrayList<>();
        for (Historico h : this.historico) {
            res.add(h.clone());
        }
        return res;
    }

    public PlaylistFavoritos getFavoritos() {
        return biblioteca.getFavoritos();
    }
    
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMorada(String morada) {
        this.morada = morada;
    }

    public void setPlano(PlanoSubscricao plano) {
        this.plano = plano;
    }

    public void setBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca.clone();
    }

    public void setPlaylistsPrivadas(List<Playlist> playlistsPrivadas) {
        Biblioteca novaBiblioteca = new Biblioteca();
        novaBiblioteca.setFavoritos(this.biblioteca.getFavoritos());
        
        for (Playlist p : playlistsPrivadas) {
            novaBiblioteca.adicionarPlaylist(p.clone());
        }
        
        for (Album a : this.biblioteca.getAlbuns()) {
            novaBiblioteca.adicionarAlbum(a);
        }
        
        this.biblioteca = novaBiblioteca;
    }

    public void setHistorico(List<Historico> historico) {
        this.historico = new ArrayList<>();
        for (Historico h : historico) {
            this.historico.add(h.clone());
        }
    }
    
    public void setFavoritos(PlaylistFavoritos favoritos) {
        if (favoritos != null) {
            this.biblioteca.setFavoritos(favoritos.clone());
        } else {
            this.biblioteca.setFavoritos(new PlaylistFavoritos());
        }
    }
    
    
    public Utilizador clone() {
        return new Utilizador(this);
    }
    
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Utilizador u = (Utilizador) o;
        return this.nome.equals(u.getNome()) &&
               this.email.equals(u.getEmail()) &&
               this.morada.equals(u.getMorada()) &&
               this.plano.equals(u.getPlano()) &&
               this.biblioteca.equals(u.getBiblioteca()) &&
               this.getHistorico().equals(u.getHistorico());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(this.nome).append("\n");
        sb.append("Email: ").append(this.email).append("\n");
        sb.append("Morada: ").append(this.morada).append("\n");
        sb.append("Plano: ").append(this.plano.getClass().getSimpleName()).append("\n");
        return sb.toString();
    }

    public void adicionarAoHistorico(String nomeMusica) {
        Historico h = new Historico(nomeMusica, LocalDate.now());
        this.historico.add(h);
    }

    public boolean isFree() {
        return this.plano.getClass().getSimpleName().equals("Free");
    }

    public boolean podeCriarPlaylist() {
        return !isFree();
    }

    public void adicionarPlaylist(Playlist p) {
        if (!podeCriarPlaylist()) {
            throw new IllegalStateException("Utilizadores com plano Free não podem criar playlists.");
        }
        
        this.biblioteca.adicionarPlaylist(p);
    }

    public void adicionarAlbum(Album a) {
        this.biblioteca.adicionarAlbum(a);
    }
}
