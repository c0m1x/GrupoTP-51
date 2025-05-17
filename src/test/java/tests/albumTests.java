package tests;

import model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class albumTests {

    @Test
    public void testCriarMusicasEUtilizadores() {
        Musica m1 = new Musica("Shape of You", "Ed Sheeran", "Divide",
                "Letra da música", "C D E", "Pop", 3.5);

        Musica m2 = new Musica("Blinding Lights", "The Weeknd", "After Hours",
                "Letra da música", "E F G", "Synthwave", 3.2);

        Utilizador u1 = new Utilizador("Alice", "alice@example.com", "Rua A", new Free());
        Utilizador u2 = new Utilizador("Bob", "bob@example.com", "Rua B", new PremiumBase());
        Utilizador u3 = new Utilizador("Charlie", "charlie@example.com", "Rua C", new PremiumTop());

        assertEquals("Alice", u1.getNome());
        assertTrue(u1.isFree());
        assertFalse(u2.isFree());
    }

    @Test
    public void testAdicionarPlaylistPrivada() {
        Utilizador u = new Utilizador("Carlos", "carlos@example.com", "Rua X", new PremiumBase());

        Playlist p = new Playlist("Minhas Favoritas");

        Musica m = new Musica("Happier Than Ever", "Billie Eilish", "Happier Than Ever",
                "Letra", "Notas musicais", "Alternative", 4.5);
        p.adicionarMusica(m);

        u.adicionarPlaylist(p);

        List<Playlist> playlists = u.getPlaylistsPrivadas();
        assertEquals(1, playlists.size());
        assertEquals("Minhas Favoritas", playlists.get(0).getNome());
        assertEquals(1, playlists.get(0).getMusicas().size());
        assertEquals("Happier Than Ever", playlists.get(0).getMusicas().get(0).getNome());
    }

    @Test
    public void testPlaylistDuplicadaLancaErro() {
        Utilizador u = new Utilizador("Diana", "diana@example.com", "Rua Z", new PremiumTop());

        Playlist p1 = new Playlist("Workout");
        Playlist p2 = new Playlist("Workout");

        u.adicionarPlaylist(p1);
        assertThrows(IllegalArgumentException.class, () -> {
            u.adicionarPlaylist(p2);
        });
    }

    @Test
    public void testDuracaoMusicaValida() {
        Musica m = new Musica("Thunder", "Imagine Dragons", "Evolve",
                "Letra", "A B C", "Rock", 3.1);

        assertTrue(m.getDuracao() > 0);
    }

    @Test
    public void testFreeNaoPodeCriarPlaylist() {
        Utilizador u = new Utilizador("Eva", "eva@example.com", "Rua Y", new Free());
        assertFalse(u.podeCriarPlaylist());
    }

    @Test
    public void testPremiumPodeCriarPlaylist() {
        Utilizador u = new Utilizador("Filipe", "filipe@example.com", "Rua W", new PremiumBase());
        assertTrue(u.podeCriarPlaylist());
    }
}
