package model;
import java.time.LocalDate;

public class Historico {
    private String nomeMusica;
    private LocalDate data;

    public Historico() {
        this.nomeMusica = "";
        this.data = LocalDate.now();
    }

    public Historico(String nomeMusica, LocalDate data) {
        this.nomeMusica = nomeMusica;
        this.data = data;
    }

    public Historico(Historico h) {
        this.nomeMusica = h.getNomeMusica();
        this.data = h.getData();
    }

    public String getNomeMusica() {
        return nomeMusica;
    }

    public LocalDate getData() {
        return data;
    }

    public void setNomeMusica(String nomeMusica) {
        this.nomeMusica = nomeMusica;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Historico clone() {
        return new Historico(this);
    }

    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Historico h = (Historico) o;
        return this.nomeMusica.equals(h.getNomeMusica()) &&
               this.data.equals(h.getData());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome da Música: ").append(this.nomeMusica).append("\n");
        sb.append("Data: ").append(this.data).append("\n");
        return sb.toString();
    }
}
