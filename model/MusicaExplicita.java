package model;

public class MusicaExplicita extends Musica {
    private static final long serialVersionUID = 1L;

    public MusicaExplicita() {
        super();
    }

    public MusicaExplicita(String nome, String artista, String nomeEditora, String letra, String notasMusicais, String genero, Double duracao) {
        super(nome, artista, nomeEditora, letra, notasMusicais, genero, duracao);
    }

    public MusicaExplicita(MusicaExplicita m) {
        super(m);
    }

    @Override
    public boolean isExplicita() {
        return true;
    }

    @Override
    public MusicaExplicita clone() {
        return new MusicaExplicita(this);
    }
    @Override
    public String toString() {
        return super.toString() + "⚠️ Conteúdo Explícito\n";
    }
    
}
