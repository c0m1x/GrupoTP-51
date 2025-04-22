import java.io.Serializable;

public class Utilizador implements Serializable{
    private String nome;
    private String email;
    private String morada;
    private PlanoSubscricao plano;

    public Utilizador() {
        this.nome = "";
        this.email = "";
        this.morada = "";
        this.plano = null;
    }

    public Utilizador(String nome, String email, String morada, PlanoSubscricao plano) {
        this.nome = nome;
        this.email = email;
        this.morada = morada;
        this.plano = plano;
    }

    public Utilizador (Utilizador umUtilizador){
        this.nome = umUtilizador.getNome();
        this.email = umUtilizador.getEmail();
        this.morada = umUtilizador.getMorada();
        this.plano = umUtilizador.getPlano();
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

    public PlanoSubscricao getPlano(){
        return plano;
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

    public void setPlano(PlanoSubscricao plano){
        this.plano = plano;
    }

    public Utilizador clone(){
        return new Utilizador(this);
    }

    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Utilizador u = (Utilizador) o;
        return this.nome.equals(u.getNome()) &&
               this.email.equals(u.getEmail()) &&
               this.morada.equals(u.getMorada()) &&
               this.plano.equals(u.getPlano());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(this.nome).append("\n");
        sb.append("Email: ").append(this.email).append("\n");
        sb.append("Morada: ").append(this.morada).append("\n");
        sb.append("Plano: ").append(this.plano).append("\n");
        return sb.toString();
    }

}
