package model;

public class MusicaMultimedia extends Musica {
    private static final long serialVersionUID = 1L;

    private String videoUrl;

    public MusicaMultimedia() {
        super();
        this.videoUrl = "";
    }

    // Construtor baseado em uma Musica existente e o vídeo associado
    public MusicaMultimedia(Musica musicaBase, String videoUrl) {
        super(musicaBase);
        this.videoUrl = videoUrl;
    }

    // Construtor completo, para evitar dependência da classe base
    public MusicaMultimedia(String nome, String artista, String nomeEditora, String letra, String notasMusicais,
                            String genero, Double duracao, String videoUrl) {
        super(nome, artista, nomeEditora, letra, notasMusicais, genero, duracao);
        this.videoUrl = videoUrl;
    }

    public MusicaMultimedia(MusicaMultimedia m) {
        super(m);
        this.videoUrl = m.videoUrl;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public boolean isMultimedia() {
        return true;
    }

    @Override
    public MusicaMultimedia clone() {
        return new MusicaMultimedia(this);
    }

    @Override
    public String toString() {
        return super.toString() + "🎬 Vídeo: " + videoUrl + "\n";
    }
}
