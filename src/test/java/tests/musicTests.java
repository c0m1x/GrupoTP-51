package tests;

import model.Musica;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class musicTests {

    private Musica musica;

    /**
     * Configuração inicial para os testes.
     * Cria uma instância de Musica com valores padrão.
     */
    @BeforeEach
    public void setUp() {
        musica = new Musica("Nome", "Artista", "Editora", "Letra", "C D E", "Pop", 3.5);
    }

    /**
     * Testa a criação de um objeto Musica com o construtor vazio.
     * Verifica se os valores padrão são atribuídos corretamente.
     */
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
    }

    /**
     * Testa a criação de um objeto Musica com o construtor que recebe parâmetros.
     * Verifica se os valores atribuídos são corretamente recuperados.
     */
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
    }

    /**
    * Testa o método clone da classe Musica.
    * Verifica se o objeto clonado é igual ao original mas não é o mesmo objeto (referência diferente).
    */
    @Test
    public void testClone() {
        Musica clone = musica.clone();
        assertEquals(musica, clone);
        assertNotSame(musica, clone);
    }

    /**
    * Testa o método equals da classe Musica.
    * Verifica igualdade baseada em nome e artista, e que objetos diferentes, nulos ou de outras classes não são iguais.
    */
    @Test
    public void testEquals() {
        Musica igual = new Musica("Nome", "Artista", "OutraEditora", "OutraLetra", "X Y Z", "OutroGenero", 10.0);
        Musica diferente = new Musica("Outro", "Outro", "Editora", "Letra", "Notas", "Rock", 4.0);
        assertEquals(musica, igual); // porque equals só compara nome e artista
        assertNotEquals(musica, diferente);
        assertNotEquals(musica, null);
        assertNotEquals(musica, new Object());
    }

    /**
    * Testa o método registarReproducao da classe Musica.
    * Verifica se o contador de reproduções é incrementado corretamente.
    */
    @Test
    public void testRegistarReproducao() {
        assertEquals(0, musica.getContador());
        musica.registarReproducao();
        assertEquals(1, musica.getContador());
    }

    /**
    * Testa os métodos setters e getters da classe Musica.
    * Verifica se os valores atribuídos via setters são corretamente recuperados pelos getters.
    */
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

        assertEquals("Nova", musica.getNome());
        assertEquals("Novo Artista", musica.getArtista());
        assertEquals("Nova Editora", musica.getNomeEditora());
        assertEquals("Nova Letra", musica.getLetra());
        assertEquals("E F G", musica.getNotasMusicais());
        assertEquals("Rock", musica.getGenero());
        assertEquals(5.0, musica.getDuracao());
        assertEquals(10, musica.getContador());
    }

    /**
    * Testa o método toString da classe Musica.
    * Verifica se a string gerada contém informações essenciais da música.
    */
    @Test
    public void testToStringNotEmpty() {
        String toString = musica.toString();
        assertTrue(toString.contains("Nome: Nome"));
        assertTrue(toString.contains("Intérprete: Artista"));
        assertTrue(toString.contains("Duração: 3.5"));
    }
}
