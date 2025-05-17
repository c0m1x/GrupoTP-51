package tests;

import model.Musica;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class musicTests {

    private Musica musica;

    @BeforeEach
    public void setUp() {
        musica = new Musica("Nome", "Artista", "Editora", "Letra", "C D E", "Pop", 3.5, true, "http://video.com");
    }

    @Test
    public void testConstrutorVazio() {
        Musica m = new Musica();
        assertEquals("", m.getNome());
        assertEquals("", m.getArtista());
        assertEquals("", m.getNomeEditora());
        assertEquals("", m.getLetra());
        assertEquals("", m.getNotasMusicais());
        assertEquals("", m.getGenero());
        assertEquals(0.0, m.getDuracao());
        assertEquals(0, m.getContador());
        assertFalse(m.isExplicita());
        assertEquals("", m.getVideoUrl());
    }

    @Test
    public void testConstrutorParametros() {
        assertEquals("Nome", musica.getNome());
        assertEquals("Artista", musica.getArtista());
        assertEquals("Editora", musica.getNomeEditora());
        assertEquals("Letra", musica.getLetra());
        assertEquals("C D E", musica.getNotasMusicais());
        assertEquals("Pop", musica.getGenero());
        assertEquals(3.5, musica.getDuracao());
        assertEquals(0, musica.getContador());
        assertTrue(musica.isExplicita());
        assertEquals("http://video.com", musica.getVideoUrl());
    }

    @Test
    public void testClone() {
        Musica clone = musica.clone();
        assertEquals(musica, clone);
        assertNotSame(musica, clone);
    }

    @Test
    public void testIsMultimedia() {
        assertTrue(musica.isMultimedia());
        musica.setVideoUrl("");
        assertFalse(musica.isMultimedia());
        musica.setVideoUrl(null);
        assertFalse(musica.isMultimedia());
    }

    @Test
    public void testEquals() {
        Musica igual = new Musica("Nome", "Artista", "Editora", "Letra", "C D E", "Pop", 3.5, true, "http://video.com");
        Musica diferente = new Musica("Outro", "Outro", "Outro", "Outra", "Notas", "Rock", 4.0, false, "");
        assertEquals(musica, igual);
        assertNotEquals(musica, diferente);
        assertNotEquals(musica, null);
        assertNotEquals(musica, new Object());
    }

    @Test
    public void testRegistarReproducao() {
        assertEquals(0, musica.getContador());
        musica.registarReproducao();
        assertEquals(1, musica.getContador());
    }

    @Test
    public void testSettersAndGetters() {
        musica.setNome("Nova");
        musica.setArtista("Novo Artista");
        musica.setNomeEditora("Nova Editora");
        musica.setLetra("Nova Letra");
        musica.setNotasMusicais("E F G");
        musica.setGenero("Rock");
        musica.setDuracao(5.0);
        musica.setContador(10);
        musica.setExplicita(false);
        musica.setVideoUrl("novo.url");

        assertEquals("Nova", musica.getNome());
        assertEquals("Novo Artista", musica.getArtista());
        assertEquals("Nova Editora", musica.getNomeEditora());
        assertEquals("Nova Letra", musica.getLetra());
        assertEquals("E F G", musica.getNotasMusicais());
        assertEquals("Rock", musica.getGenero());
        assertEquals(5.0, musica.getDuracao());
        assertEquals(10, musica.getContador());
        assertFalse(musica.isExplicita());
        assertEquals("novo.url", musica.getVideoUrl());
    }

    @Test
    public void testToStringNotEmpty() {
        String toString = musica.toString();
        assertTrue(toString.contains("Nome: Nome"));
        assertTrue(toString.contains("Intérprete: Artista"));
        assertTrue(toString.contains("Duração: 3.5"));
    }
}
