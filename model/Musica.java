
public class Musica {

    private String nome;
    private String interprete;
    private String nomeEditora;
    private String letra;
    private String notasMusicais;
    private String genero;
    private Double duracao;
    private String id;
    private MusicaTipo tipo;


    public Musica() {
        this.nome = "";
        this.interprete = "";
        this.nomeEditora = "";
        this.letra = "";
        this.notasMusicais = "";
        this.genero = "";
        this.duracao = null;
        this.id = "";
        this.tipo = null;
    }

    public Musica(String nome, String interprete, String nomeEditora, String letra, String notasMusicais, String genero, Double duracao, String id, MusicaTipo tipo) {
        this.nome = nome;
        this.interprete = interprete;
        this.nomeEditora = nomeEditora;
        this.letra = letra;
        this.notasMusicais = notasMusicais;
        this.genero = genero;
        this.duracao = duracao;
        this.id = id;
        this.tipo = tipo;
    }

    public Musica (Musica umaMusica){
        this.nome = getNome();
        this.interprete = getInterprete();
        this.nomeEditora = getNomeEditora();
        this.letra = getLetra();
        this.notasMusicais = getNotasMusicais();
        this.genero = getGenero();
        this.duracao = getDuracao();
        this.id = getId();
        this.tipo = getTipo();
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setInterprete(String interprete) {
        this.interprete = interprete;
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

    public void setId(String id) {
        this.id = id;
    }

    public void setTipo(MusicaTipo tipo) {
        this.tipo = tipo;
    }

    public MusicaTipo getTipo() {
        return tipo;
    }

    public String getId() {
        return id;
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

    public String getInterprete() {
        return interprete;
    }

    public String getNome() {
        return nome;
    }
}

