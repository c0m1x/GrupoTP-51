public class Utilizador {
    private String nome;
    private String email;
    private String morada;
    private int pontos;

    public Utilizador() {
        this.nome = "";
        this.email = "";
        this.morada = "";
        this.pontos = 0;
    }

    public Utilizador(String nome, String email, String morada, int pontos) {
        this.nome = nome;
        this.email = email;
        this.morada = morada;
        this.pontos = pontos;
    }

    public Utilizador (Utilizador umUtilizador){
        this.nome = getNome();
        this.email = getEmail();
        this.morada = getMorada();
        this.pontos = getPontos();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getMorada() {
        return morada;
    }

    public int getPontos() {
        return pontos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMorada(String morada) {
        this.morada = morada;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    

    
}
