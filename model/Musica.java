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

    public Musica() {
        this.nome = "";
        this.artista = "";
        this.nomeEditora = "";
        this.letra = "";
        this.notasMusicais = "";
        this.genero = "";
        this.duracao = 0.0;
    }

    public Musica(String nome, String artista, String nomeEditora, String letra, String notasMusicais, String genero, Double duracao) {
        this.nome = nome;
        this.artista = artista;
        this.nomeEditora = nomeEditora;
        this.letra = letra;
        this.notasMusicais = notasMusicais;
        this.genero = genero;
        this.duracao = duracao;
    }

    public Musica(Musica m) {
        this.nome = m.nome;
        this.artista = m.artista;
        this.nomeEditora = m.nomeEditora;
        this.letra = m.letra;
        this.notasMusicais = m.notasMusicais;
        this.genero = m.genero;
        this.duracao = m.duracao;
    }

    public String getNome() {
        return nome;
    }

    public String getArtista() {
        return artista;
    }

    public String getNomeEditora() {
        return nomeEditora;
    }

    public String getLetra() {
        return letra;
    }

    public String getNotasMusicais() {
        return notasMusicais;
    }

    public String getGenero() {
        return genero;
    }

    public Double getDuracao() {
        return duracao;
    }

    public boolean isExplicita() {
        return false; // padrão para músicas comuns
    }

    @Override
    public Musica clone() {
        return new Musica(this);
    }

    @Override
    public String toString() {
        return "🎵 Nome: " + nome + "\n" +
               "🎤 Artista: " + artista + "\n" +
               "🏷️ Editora: " + nomeEditora + "\n" +
               "🎶 Gênero: " + genero + "\n" +
               String.format("⏱️ Duração: %.2f min\n", duracao);
    }
    
}
