package tests;

import model.*;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class userTests {

    @Test
    public void testConstrutorComParametros() {
        PlanoSubscricao plano = new Free(); 
        Utilizador u = new Utilizador("João", "joao@email.com", "Rua 123", plano);

        assertEquals("João", u.getNome());
        assertEquals("joao@email.com", u.getEmail());
        assertEquals("Rua 123", u.getMorada());
        assertEquals(plano, u.getPlano());
    }

    @Test
    public void testSettersAndGetters() {
        Utilizador u = new Utilizador();
        u.setNome("Maria");
        u.setEmail("maria@email.com");
        u.setMorada("Av. Central");

        assertEquals("Maria", u.getNome());
        assertEquals("maria@email.com", u.getEmail());
        assertEquals("Av. Central", u.getMorada());
    }

    @Test
    public void testIsFreeAndPodeCriarPlaylist() {
        Utilizador u = new Utilizador();
        u.setPlano(new Free());

        assertTrue(u.isFree());
        assertFalse(u.podeCriarPlaylist());

        u.setPlano(new PremiumBase()); 
        assertFalse(u.isFree());
        assertTrue(u.podeCriarPlaylist());
    }

    @Test
    public void testAdicionarPlaylist() {
        Utilizador u = new Utilizador();
        Playlist p1 = new Playlist("Chill");
        u.adicionarPlaylist(p1);

        assertEquals(1, u.getPlaylistsPrivadas().size());
        assertEquals("Chill", u.getPlaylistsPrivadas().get(0).getNome());
    }

    @Test
    public void testAdicionarPlaylistDuplicadaLancaErro() {
        Utilizador u = new Utilizador();
        Playlist p1 = new Playlist("Chill");
        u.adicionarPlaylist(p1);

        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
            u.adicionarPlaylist(new Playlist("Chill"));
        });

        assertEquals("A playlist já existe nas playlists privadas do utilizador.", thrown.getMessage());
    }
}
