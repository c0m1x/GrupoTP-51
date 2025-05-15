package model;

import java.util.ArrayList;
import java.util.List;

public class PlaylistFavoritos extends Playlist {

    private static final String NOME_FIXO = "Favoritos";

    public PlaylistFavoritos() {
        super(NOME_FIXO, new ArrayList<>());
    }

    public PlaylistFavoritos(List<Musica> musicas) {
        super(NOME_FIXO, new ArrayList<>());
        for (Musica m : musicas) {
            adicionarMusica(m);
        }
    }

    @Override
    public void setNome(String nome) {
        System.out.println("⚠️ O nome da playlist Favoritos não pode ser alterado.");
    }

    @Override
    public void adicionarMusica(Musica musica) {
        if (musica == null) return;

        for (Musica m : getMusicas()) {
            if (m.equals(musica)) {
                return;
            }
        }

        super.adicionarMusica(musica);
    }

    public void removerMusica(Musica musica) {
        if (musica == null) return;
    
        super.getMusicas().removeIf(m -> m.equals(musica));

    }
    

    @Override
    public PlaylistFavoritos clone() {
        return new PlaylistFavoritos(this.getMusicas());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PlaylistFavoritos)) return false;
        return super.equals(o);
    }

    @Override
    public String toString() {
        return "🎵 Playlist de Favoritos:\n" + super.toString();
    }
}
