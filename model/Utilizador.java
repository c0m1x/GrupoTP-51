package model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Utilizador implements Serializable {
    private String nome;
    private String email;
    private String morada;
    private PlanoSubscricao plano;
    private List<Playlist> playlistsPrivadas;
    private PlaylistFavoritos favoritos;
    private List<Historico> historico;

    public Utilizador() {
        this.nome = "";
        this.email = "";
        this.morada = "";
        this.plano = null;
        this.playlistsPrivadas = new ArrayList<>();
        this.historico = new ArrayList<>();
        this.favoritos = new PlaylistFavoritos();
    }

    public Utilizador(String nome, String email, String morada, PlanoSubscricao plano) {
        this.nome = nome;
        this.email = email;
        this.morada = morada;
        this.plano = plano;
        this.playlistsPrivadas = new ArrayList<>();
        this.historico = new ArrayList<>();
    }

    public Utilizador(Utilizador umUtilizador) {
        this.nome = umUtilizador.getNome();
        this.email = umUtilizador.getEmail();
        this.morada = umUtilizador.getMorada();
        this.plano = umUtilizador.getPlano();
        this.playlistsPrivadas = umUtilizador.getPlaylistsPrivadas();
        this.historico = umUtilizador.getHistorico();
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

    public List<Playlist> getPlaylistsPrivadas() {
        List<Playlist> res = new ArrayList<>();
        for (Playlist p : this.playlistsPrivadas) {
            res.add(p.clone());
        }
        return res;
    }

    public List<Historico> getHistorico() {
        List<Historico> res = new ArrayList<>();
        for (Historico h : this.historico) {
            res.add(h.clone());
        }
        return res;
    }

    public PlaylistFavoritos getFavoritos() {
        return favoritos.clone();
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

    public void setPlaylistsPrivadas(List<Playlist> playlistsPrivadas) {
        this.playlistsPrivadas = new ArrayList<>();
        for (Playlist p : playlistsPrivadas) {
            this.playlistsPrivadas.add(p.clone());
        }
    }

    public void setHistorico(List<Historico> historico) {
        this.historico = new ArrayList<>();
        for (Historico h : historico) {
            this.historico.add(h.clone());
        }
    }
    public void setFavoritos(PlaylistFavoritos favoritos) {
        if (favoritos != null) {
            this.favoritos = favoritos.clone();
        } else {
            this.favoritos = new PlaylistFavoritos(); // evita null
        }
    }
    
    
    public Utilizador clone() {
        Utilizador res = new Utilizador(this);
        res.setFavoritos(this.favoritos);
        return res;
    }
    
    

    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Utilizador u = (Utilizador) o;
        return this.nome.equals(u.getNome()) &&
               this.email.equals(u.getEmail()) &&
               this.morada.equals(u.getMorada()) &&
               this.plano.equals(u.getPlano()) &&
               this.getPlaylistsPrivadas().equals(u.getPlaylistsPrivadas()) &&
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

    public boolean isFree() {
        return this.plano.getClass().getSimpleName().equals("Free");
    }

    public boolean podeCriarPlaylist() {
        return !isFree();
    }

    public void adicionarPlaylist(Playlist p) {
        for (Playlist existente : this.playlistsPrivadas) {
            if (existente.getNome().equals(p.getNome())) {
                throw new IllegalArgumentException("A playlist já existe nas playlists privadas do utilizador.");
            }
        }
        this.playlistsPrivadas.add(p.clone());
    }
}
