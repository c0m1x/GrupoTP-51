package model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Representa uma música com atributos como nome, artista, editora,
 * letra, notas musicais, género, duração e um contador de reproduções.
 */
public class Musica implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nome;
    private String artista;
    private String nomeEditora;
    private String letra;
    private String notasMusicais;
    private String genero;
    private Double duracao;
    private int contador;

    /**
     * Construtor vazio que inicializa todos os campos com valores padrão.
     */
    public Musica() {
        this.nome = "";
        this.artista = "";
        this.nomeEditora = "";
        this.letra = "";
        this.notasMusicais = "";
        this.genero = "";
        this.duracao = 0.0;
        this.contador = 0;
    }

    /**
     * Construtor que inicializa a música com os valores fornecidos,
     * iniciando o contador de reproduções a zero.
     * 
     * @param nome Nome da música.
     * @param artista Nome do artista.
     * @param nomeEditora Nome da editora.
     * @param letra Letra da música.
     * @param notasMusicais Notas musicais da música.
     * @param genero Género da música.
     * @param duracao Duração da música em minutos.
     */
    public Musica(String nome, String artista, String nomeEditora, String letra, String notasMusicais,
                  String genero, Double duracao) {
        this.nome = nome;
        this.artista = artista;
        this.nomeEditora = nomeEditora;
        this.letra = letra;
        this.notasMusicais = notasMusicais;
        this.genero = genero;
        this.duracao = duracao;
        this.contador = 0;
    }

    /**
     * Construtor de cópia que cria uma nova instância com os mesmos valores de outra música.
     * 
     * @param umaMusica Música a copiar.
     */
    public Musica(Musica umaMusica) {
        this.nome = umaMusica.getNome();
        this.artista = umaMusica.getArtista();
        this.nomeEditora = umaMusica.getNomeEditora();
        this.letra = umaMusica.getLetra();
        this.notasMusicais = umaMusica.getNotasMusicais();
        this.genero = umaMusica.getGenero();
        this.duracao = umaMusica.getDuracao();
        this.contador = umaMusica.getContador();
    }

    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public void setNomeEditora(String nomeEditora) {
        this.nomeEditora = nomeEditora;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public void setNotasMusicais(String notasMusicais) {
        this.notasMusicais = notasMusicais;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setDuracao(Double duracao) {
        this.duracao = duracao;
    }

    public void setContador(int contador){
        this.contador = contador;
    }

    // Getters

    public Double getDuracao() {
        return duracao;
    }

    public String getGenero() {
        return genero;
    }

    public String getNotasMusicais() {
        return notasMusicais;
    }

    public String getLetra() {
        return letra;
    }

    public String getNomeEditora() {
        return nomeEditora;
    }

    public String getArtista() {
        return artista;
    }

    public String getNome() {
        return nome;
    }

    public Integer getContador(){
        return contador;
    }

    /**
     * Cria uma cópia da música atual.
     * 
     * @return Clone da música.
     */
    public Musica clone() {
        return new Musica(this);
    }

    /**
     * Incrementa o contador de reproduções desta música.
     */
    public void registarReproducao(){
        this.contador++;
    }

    /**
     * Compara esta música com outro objeto para verificar igualdade.
     * São iguais se tiverem o mesmo nome e artista.
     * 
     * @param o Objeto a comparar.
     * @return true se forem iguais, false caso contrário.
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Musica musica = (Musica) o;
        return nome.equals(musica.nome) &&
               artista.equals(musica.artista);
    }

    /**
     * Gera um código hash baseado no nome e artista.
     * 
     * @return Código hash da música.
     */
    public int hashCode() {
        return Objects.hash(nome, artista);
    }

    /**
     * Representação textual da música, mostrando seus atributos.
     * 
     * @return String com detalhes da música.
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(this.nome).append("\n");
        sb.append("Intérprete: ").append(this.artista).append("\n");
        sb.append("Nome Editora: ").append(this.nomeEditora).append("\n");
        sb.append("Letra: ").append(this.letra).append("\n");
        sb.append("Notas Musicais: ").append(this.notasMusicais).append("\n");
        sb.append("Género: ").append(this.genero).append("\n");
        sb.append("Duração: ").append(this.duracao).append("\n");
        return sb.toString();
    }

}
