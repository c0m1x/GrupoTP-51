package tests;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException;
import exceptions.PlaylistErroException;

import static org.junit.jupiter.api.Assertions.*;

public class playlistTests {

    private Playlist playlist;
    private Musica musica1;
    private Musica musica2;
    private Utilizador utilizador;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist("Favoritas");
    
        musica1 = new Musica(
            "Música A", "Artista X", "Editora1",
            "Letra da música A", "C D E", "Pop",
            200.0
        );
    
        musica2 = new Musica(
            "Música B", "Artista Y", "Editora2",
            "Letra da música B", "E F G", "Rock",
            180.0
        );
    
        playlist.adicionarMusica(musica1);
        playlist.adicionarMusica(musica2);
    
        utilizador = new Utilizador(
            "João", 
            "joao123@gmail.com", 
            "Rua das Flores, nº 317", 
            new PremiumTop()
        );
    
        try {
            utilizador.setPlano(new PremiumTop());
            utilizador.adicionarPlaylist(playlist);
        } catch (PlaylistErroException | PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
            fail("Falha ao preparar setup: " + e.getMessage());
        }
    }


    @Test
    public void testAdicionarMusica() {
        assertEquals(2, playlist.getMusicas().size());
        Musica musica3 = new Musica("Música C", "Artista Z", "Editora3",
            "Letra da música C", "A B C", "Jazz",
            220.0);
        playlist.adicionarMusica(musica3);
        assertEquals(3, playlist.getMusicas().size());
    }

    @Test
    public void testReproduzirNormal() {
        playlist.reproduzirNormal(utilizador);
        assertEquals(musica1, playlist.getMusicaAtual());
    }

    @Test
    public void testReproduzirAleatorio() {
        playlist.reproduzirAleatorio(utilizador);
        assertNotNull(playlist.getMusicaAtual());
    }

    @Test
    public void testAvancarModoNormal() {
        playlist.reproduzirNormal(utilizador);
        playlist.avancar(utilizador);
        assertEquals(musica2, playlist.getMusicaAtual());
    }

    @Test
    public void testAvancarModoAleatorio() {
        playlist.reproduzirAleatorio(utilizador);
        Musica anterior = playlist.getMusicaAtual();
        playlist.avancar(utilizador);
        Musica atual = playlist.getMusicaAtual();
        assertNotNull(atual);
        // Pode ser igual se só houver uma música
    }

    @Test
    public void testRetroceder() {
        playlist.reproduzirNormal(utilizador);
        playlist.avancar(utilizador); // Avança para índice 1
        playlist.retroceder(utilizador);
        assertEquals(musica1, playlist.getMusicaAtual());
    }

    @Test
    public void testClone() {
        Playlist clone = playlist.clone();
        assertNotSame(clone, playlist);
        assertEquals(clone.getNome(), playlist.getNome());
        assertEquals(clone.getMusicas(), playlist.getMusicas());
    }

    @Test
    public void testEquals() {
        Playlist p2 = new Playlist("Favoritas");
        p2.adicionarMusica(new Musica("Música A", "Artista X", "Editora1",
            "Letra da música A", "C D E", "Pop",
            200.0));
        p2.adicionarMusica(new Musica("Música B", "Artista Y", "Editora2",
            "Letra da música B", "E F G", "Rock",
            180.0));
        assertEquals(playlist, p2);
    }

    @Test
    public void testToString() {
        String result = playlist.toString();
        assertTrue(result.contains("Nome da Playlist: Favoritas"));
        assertTrue(result.contains("Música A"));
        assertTrue(result.contains("Música B"));
    }
}
