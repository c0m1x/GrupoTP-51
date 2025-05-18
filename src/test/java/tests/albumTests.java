package tests;

import model.*;
import org.junit.jupiter.api.Test;

import exceptions.PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException;
import exceptions.PlaylistErroException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class albumTests {

    /**
     * Testa a criação de objetos {@link Musica} e {@link Utilizador} com diferentes planos de subscrição.
     * Verifica se os valores atribuídos são corretamente recuperados e se o método {@code isFree()} funciona.
     */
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

    /**
     * Testa a criação de uma playlist e a adição de músicas a ela.
     * Verifica se as músicas foram corretamente adicionadas à playlist.
     */
    @Test
    public void testDuracaoMusicaValida() {
        Musica m = new Musica("Thunder", "Imagine Dragons", "Evolve",
                "Letra", "A B C", "Rock", 3.1);

        assertTrue(m.getDuracao() > 0);
    }

    /**
     * Testa a criação de uma playlist e a adição de músicas a ela.
     * Verifica se as músicas foram corretamente adicionadas à playlist.
     */
    @Test
    public void testFreeNaoPodeCriarPlaylist() {
        Utilizador u = new Utilizador("Eva", "eva@example.com", "Rua Y", new Free());
        assertFalse(u.podeCriarPlaylist());
    }

    /**
     * Testa a criação de uma playlist e a adição de músicas a ela.
     * Verifica se as músicas foram corretamente adicionadas à playlist.
     */
    @Test
    public void testPremiumPodeCriarPlaylist() {
        Utilizador u = new Utilizador("Filipe", "filipe@example.com", "Rua W", new PremiumBase());
        assertTrue(u.podeCriarPlaylist());
    }


    /**
     * Testa a adição de uma playlist a um utilizador com plano Free.
     * Espera-se que uma exceção seja lançada.
     */
    @Test
    public void testAdicionarPlaylistsValidas() {
    Utilizador u = new Utilizador("Lucas", "lucas@email.com", "Rua Nova", new PremiumBase());
    Playlist p1 = new Playlist("Hits do Verão");

    try {
        u.adicionarPlaylist(p1);
    } catch (PlaylistErroException | PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
        fail("Exceção não era esperada ao adicionar uma playlist válida: " + e.getMessage());
    }

    assertEquals(1, u.getPlaylistsPrivadas().size());
    assertEquals("Hits do Verão", u.getPlaylistsPrivadas().get(0).getNome());
    }

    /**
     * Testa a adição de uma playlist a um utilizador com plano Free.
     * Espera-se que uma exceção seja lançada.
     */
    @Test
    public void testFreeNaoPodeAdicionarPlaylist() {
        Utilizador u = new Utilizador("Bruno", "bruno@email.com", "Rua K", new Free());
        Playlist p = new Playlist("Rock Nacional");

        Exception excecao = assertThrows(PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException.class, () -> {
            u.adicionarPlaylist(p);
        });

        assertEquals("Utilizadores com plano Free não podem criar playlists.", excecao.getMessage());
    }
}
