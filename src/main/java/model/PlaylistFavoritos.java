package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa uma playlist especial chamada "Favoritos".
 * Esta playlist impede músicas duplicadas.
 * Extende a classe Playlist.
 */
public class PlaylistFavoritos extends Playlist {

    private static final String NOME_FIXO = "Favoritos";

    /**
     * Construtor padrão que inicializa a playlist com o nome fixo "Favoritos"
     * e uma lista vazia de músicas.
     */
    public PlaylistFavoritos() {
        super(NOME_FIXO, new ArrayList<>());
    }

    /**
     * Construtor que inicializa a playlist com uma lista de músicas.
     * @param musicas Lista inicial de músicas a adicionar na playlist Favoritos.
     */
    public PlaylistFavoritos(List<Musica> musicas) {
        super(NOME_FIXO, new ArrayList<>());
        for (Musica m : musicas) {
            adicionarMusica(m);
        }
    }

    /**
     * Adiciona uma música à playlist Favoritos apenas se ainda não existir nela.
     * Ignora músicas nulas ou repetidas.
     * @param musica Música a adicionar.
     */
    @Override
    public void adicionarMusica(Musica musica) {
        if (musica == null) return;

        // Verifica se a música já existe na playlist
        for (Musica m : getMusicas()) {
            if (m.equals(musica)) {
                return; // já existe, não adiciona
            }
        }

        super.adicionarMusica(musica);
    }

    /**
     * Remove uma música da playlist Favoritos, ignorando músicas nulas.
     * @param musica Música a remover.
     */
    @Override
    public void removerMusica(Musica musica) {
        if (musica == null) return;
        super.removerMusica(musica);
    }

    /**
     * Cria um clone desta playlist Favoritos.
     * @return Nova instância clone da playlist Favoritos.
     */
    @Override
    public PlaylistFavoritos clone() {
        return new PlaylistFavoritos(this.getMusicas());
    }

    /**
     * Compara esta playlist Favoritos com outro objeto.
     * @param o Objeto a comparar.
     * @return true se o objeto for PlaylistFavoritos e for igual.
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PlaylistFavoritos)) return false;
        return super.equals(o);
    }

    /**
     * Representação em String da playlist Favoritos.
     * @return String com título especial e conteúdo da playlist.
     */
    @Override
    public String toString() {
        return "🎵 Playlist de Favoritos:\n" + super.toString();
    }
}
