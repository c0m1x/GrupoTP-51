package tests;

import model.*;


import org.junit.jupiter.api.Test;

import exceptions.PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException;
import exceptions.PlaylistErroException;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class userTests {

    /**
     * Testa a criação de um objeto {@link Utilizador} com o construtor vazio.
     * Verifica se os valores padrão são atribuídos corretamente.
     */
    @Test
    public void testConstrutorComParametros() {
        PlanoSubscricao plano = new Free(); 
        Utilizador u = new Utilizador("João", "joao@email.com", "Rua 123", plano);

        assertEquals("João", u.getNome());
        assertEquals("joao@email.com", u.getEmail());
        assertEquals("Rua 123", u.getMorada());
        assertEquals(plano, u.getPlano());
    }

    /**
    * Testa os métodos setters e getters da classe {@link Utilizador}.
    * Verifica se os valores atribuídos são corretamente recuperados.
    */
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

    /**
    * Testa os métodos {@code isFree} e {@code podeCriarPlaylist} da classe {@link Utilizador}.
    * Verifica o comportamento correto conforme o tipo do plano de subscrição.
    */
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

    /**
    * Testa a adição de uma playlist privada para um utilizador com plano Premium.
    * Verifica se a playlist é adicionada corretamente sem exceções.
    */
    @Test
    public void testAdicionarPlaylistPrivada() {
        Utilizador u = new Utilizador("Ana", "ana@email.com", "Rua B", new PremiumBase());
        Playlist p = new Playlist("Rock");

        try {
            u.adicionarPlaylist(p);
        } catch (PlaylistErroException | PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
            fail("Não deveria lançar exceção: " + e.getMessage());
        }

        assertEquals(1, u.getPlaylistsPrivadas().size());
        assertEquals("Rock", u.getPlaylistsPrivadas().get(0).getNome());
    }
    
    /**
    * Testa a tentativa de adicionar uma playlist privada para um utilizador com plano Free.
    * Espera-se que seja lançada a exceção {@link PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException}.
    */
    @Test
    public void testAdicionarPlaylistFreeLancaExcecao() {
        Utilizador u = new Utilizador("Carlos", "carlos@email.com", "Rua C", new Free());
        Playlist p = new Playlist("Pop");

        Exception thrown = assertThrows(
            PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException.class,
            () -> u.adicionarPlaylist(p)
        );

        assertEquals("Utilizadores com plano Free não podem criar playlists.", thrown.getMessage());
    }

    /**
    * Testa o método clone da classe {@link Utilizador}.
    * Verifica se o objeto clonado é igual ao original, mas com referência diferente.
    */
    @Test
    public void testCloneDoUtilizador() {
        Utilizador u1 = new Utilizador("João", "joao@email.com", "Rua 123", new Free());
        Utilizador u2 = u1.clone();

        assertNotSame(u1, u2);
        assertEquals(u1, u2);
        assertEquals("João", u2.getNome());
    }

    
}
