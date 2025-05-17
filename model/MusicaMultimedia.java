package model;


/**
 * Classe que representa uma música multimídia, que pode ter um vídeo associado.
 * Implementa a interface MusicaExplicita para marcar que possui conteúdo explícito.
 */
public class MusicaMultimedia extends Musica implements MusicaExplicita {
    
    private String videoUrl;

    /**
     * Construtor padrão.
     */
    public MusicaMultimedia() {
        super();
        this.videoUrl = "";
    }

    /**
     * Construtor completo.
     * 
     * @param nome Nome da música
     * @param artista Nome do artista
     * @param nomeEditora Nome da editora
     * @param letra Letra da música
     * @param notasMusicais Notas musicais
     * @param genero Gênero musical
     * @param duracao Duração da música
     * @param videoUrl URL do vídeo associado à música
     */
    public MusicaMultimedia(String nome, String artista, String nomeEditora, String letra, 
                           String notasMusicais, String genero, Double duracao,
                           String videoUrl) {
        super(nome, artista, nomeEditora, letra, notasMusicais, genero, duracao);
        this.videoUrl = videoUrl;
    }

    /**
     * Construtor de cópia.
     * 
     * @param musica Objeto MusicaMultimedia a ser copiado
     */
    public MusicaMultimedia(MusicaMultimedia musica) {
        super(musica);
        this.videoUrl = musica.getVideoUrl();
    }

    /**
     * Obtém a URL do vídeo.
     * 
     * @return URL do vídeo
     */
    public String getVideoUrl() {
        return this.videoUrl;
    }

    /**
     * Define a URL do vídeo.
     * 
     * @param videoUrl Nova URL do vídeo
     */
    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    /**
     * Retorna o aviso de conteúdo explícito.
     * 
     * @return String com o aviso
     */
    public String getAvisoConteudoExplicito() {
        return "AVISO: Esta música contém conteúdo explícito";
    }
    
    /**
     * Verifica se o conteúdo é adequado para menores.
     * Como implementa MusicaExplicita, não é adequado para menores.
     * 
     * @return false
     */
    public boolean adequadoParaMenores() {
        return false;
    }

    /**
     * Cria e retorna uma cópia do objeto.
     * 
     * @return Uma nova instância de MusicaMultimedia com os mesmos valores
     */
    @Override
    public MusicaMultimedia clone() {
        return new MusicaMultimedia(this);
    }

    /**
     * Compara este objeto com outro para verificar igualdade.
     * 
     * @param o Objeto a ser comparado
     * @return true se os objetos forem iguais, false caso contrário
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof MusicaMultimedia)) return false;
        
        MusicaMultimedia m = (MusicaMultimedia) o;
        return this.videoUrl.equals(m.getVideoUrl());
    }

    /**
     * Retorna uma representação em string do objeto.
     * 
     * @return String representando o objeto
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("URL do Vídeo: ").append(this.videoUrl).append("\n");
        sb.append(getAvisoConteudoExplicito()).append("\n");
        return sb.toString();
    }
}