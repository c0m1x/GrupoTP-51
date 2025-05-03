package model;

import java.io.Serializable;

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
    private boolean explicita;
    private String videoUrl; // null ou "" se não for multimédia



    public Musica() {
        this.nome = "";
        this.artista = "";
        this.nomeEditora = "";
        this.letra = "";
        this.notasMusicais = "";
        this.genero = "";
        this.duracao = 0.0;
        this.contador = 0;
        this.explicita = false;
        this.videoUrl = "";
    }

    public Musica(String nome, String artista, String nomeEditora, String letra, String notasMusicais,
                  String genero, Double duracao, boolean explicita, String videoUrl) {
        this.nome = nome;
        this.artista = artista;
        this.nomeEditora = nomeEditora;
        this.letra = letra;
        this.notasMusicais = notasMusicais;
        this.genero = genero;
        this.duracao = duracao;
        this.contador = 0;
        this.explicita = explicita;
        this.videoUrl = videoUrl;
    }

    public Musica(Musica umaMusica) {
        this.nome = umaMusica.getNome();
        this.artista = umaMusica.getArtista();
        this.nomeEditora = umaMusica.getNomeEditora();
        this.letra = umaMusica.getLetra();
        this.notasMusicais = umaMusica.getNotasMusicais();
        this.genero = umaMusica.getGenero();
        this.duracao = umaMusica.getDuracao();
        this.contador = umaMusica.getContador();
        this.explicita = umaMusica.isExplicita();
        this.videoUrl = umaMusica.getVideoUrl();
    }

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

    public void setExplicita(boolean explicita) { 
        this.explicita = explicita; 
    }

    public void setVideoUrl(String videoUrl) { 
        this.videoUrl = videoUrl; 
    }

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

    public String getVideoUrl() { 
        return videoUrl; 
    }

    public Musica clone() {
        return new Musica(this);
    }

    public boolean isMultimedia() {
        return videoUrl != null && !videoUrl.isEmpty();
    }

    public boolean isExplicita() {
        return this.explicita;
    }

    public void registarReproducao(){
        this.contador++;
    }

    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Musica m = (Musica) o;
        return this.nome.equals(m.getNome()) &&
               this.artista.equals(m.getArtista()) &&
               this.nomeEditora.equals(m.getNomeEditora()) &&
               this.letra.equals(m.getLetra()) &&
               this.notasMusicais.equals(m.getNotasMusicais()) &&
               this.genero.equals(m.getGenero()) &&
               Double.compare(this.duracao, m.getDuracao()) == 0;
    }
    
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
