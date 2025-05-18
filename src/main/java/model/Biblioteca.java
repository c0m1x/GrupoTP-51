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

    /**
     * Construtor vazio que inicializa as listas de playlists e álbuns,
     * e cria uma nova playlist de favoritos.
     */
    public Biblioteca() {
        this.playlists = new ArrayList<>();
        this.albuns = new ArrayList<>();
        this.favoritos = new PlaylistFavoritos();
    }

    /**
     * Construtor de cópia que cria uma nova instância da biblioteca
     * copiando as playlists, álbuns e favoritos da outra biblioteca.
     *
     * @param outra Biblioteca a ser copiada.
     */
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

    /**
     * Obtém uma cópia da lista de playlists da biblioteca.
     *
     * @return Lista de playlists clonadas.
     */
    public List<Playlist> getPlaylists() {
        List<Playlist> res = new ArrayList<>();
        for (Playlist p : playlists) res.add(p.clone());
        return res;
    }

    /**
     * Obtém uma cópia da lista de álbuns da biblioteca.
     *
     * @return Lista de álbuns clonados.
     */
    public List<Album> getAlbuns() {
        List<Album> res = new ArrayList<>();
        for (Album a : albuns) res.add(a.clone());
        return res;
    }

    /**
     * Obtém uma cópia da playlist de favoritos.
     *
     * @return PlaylistFavoritos clonada.
     */
    public PlaylistFavoritos getFavoritos() {
        return favoritos.clone();
    }

    /**
     * Define a playlist de favoritos. Se o argumento for nulo,
     * cria uma nova playlist de favoritos vazia.
     *
     * @param favoritos PlaylistFavoritos a definir.
     */
    public void setFavoritos(PlaylistFavoritos favoritos) {
        if (favoritos != null) {
            this.favoritos = favoritos.clone();
        } else {
            this.favoritos = new PlaylistFavoritos();
        }
    }

    /**
     * Adiciona uma nova playlist à biblioteca, lançando exceção se já existir
     * uma playlist com o mesmo nome.
     *
     * @param p Playlist a adicionar.
     * @throws PlaylistErroException Se a playlist já existir na biblioteca.
     */
    public void adicionarPlaylist(Playlist p) throws PlaylistErroException{
        for (Playlist existente : this.playlists) {
            if (existente.getNome().equals(p.getNome())) {
                throw new PlaylistErroException ("Playlist já existe na biblioteca.");
            }
        }
        this.playlists.add(p.clone());
    }

    /**
     * Adiciona um novo álbum à biblioteca, lançando exceção se já existir
     * um álbum com o mesmo nome.
     *
     * @param a Álbum a adicionar.
     * @throws AlbumExisteException Se o álbum já existir na biblioteca.
     */
    public void adicionarAlbum(Album a) throws AlbumExisteException{
        for (Album existente : this.albuns) {
            if (existente.getNome().equals(a.getNome())) {
                throw new AlbumExisteException ("Álbum já existe na biblioteca.");
            }
        }
        this.albuns.add(a.clone());
    }

    /**
     * Compara esta biblioteca com outro objeto para verificar igualdade.
     *
     * @param o Objeto a comparar.
     * @return true se forem iguais, false caso contrário.
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Biblioteca biblioteca = (Biblioteca) o;
        
        if (!playlists.equals(biblioteca.playlists)) return false;
        if (!albuns.equals(biblioteca.albuns)) return false;
        return favoritos.equals(biblioteca.favoritos);
    }

    /**
     * Retorna uma representação em String da biblioteca,
     * mostrando o número de playlists e álbuns.
     *
     * @return String com resumo da biblioteca.
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Biblioteca:\n");
        sb.append("Playlists: ").append(playlists.size()).append("\n");
        sb.append("Álbuns: ").append(albuns.size()).append("\n");
        return sb.toString();
    }

    /**
     * Cria uma cópia desta biblioteca.
     *
     * @return Novo objeto Biblioteca clonado.
     */
    public Biblioteca clone() {
        return new Biblioteca(this);
    }
}
