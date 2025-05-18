package model;

import java.time.LocalDate;

/**
 * Representa uma entrada de histórico de reprodução de música,
 * armazenando o nome da música e a data em que foi reproduzida.
 */
public class Historico {
    private String nomeMusica;
    private LocalDate data;

    /**
     * Construtor vazio que inicializa com nome de música vazio
     * e data atual.
     */
    public Historico() {
        this.nomeMusica = "";
        this.data = LocalDate.now();
    }

    /**
     * Construtor que inicializa o histórico com o nome da música
     * e a data especificados.
     * 
     * @param nomeMusica Nome da música reproduzida.
     * @param data Data da reprodução.
     */
    public Historico(String nomeMusica, LocalDate data) {
        this.nomeMusica = nomeMusica;
        this.data = data;
    }

    /**
     * Construtor de cópia que cria uma nova instância de histórico
     * copiando os valores de outro objeto Historico.
     * 
     * @param h Objeto Historico a copiar.
     */
    public Historico(Historico h) {
        this.nomeMusica = h.getNomeMusica();
        this.data = h.getData();
    }

    /**
     * Devolve o nome da música associada a esta entrada de histórico.
     * 
     * @return Nome da música.
     */
    public String getNomeMusica() {
        return nomeMusica;
    }

    /**
     * Devolve a data da reprodução da música.
     * 
     * @return Data da reprodução.
     */
    public LocalDate getData() {
        return data;
    }

    /**
     * Define o nome da música para esta entrada de histórico.
     * 
     * @param nomeMusica Novo nome da música.
     */
    public void setNomeMusica(String nomeMusica) {
        this.nomeMusica = nomeMusica;
    }

    /**
     * Define a data da reprodução para esta entrada de histórico.
     * 
     * @param data Nova data da reprodução.
     */
    public void setData(LocalDate data) {
        this.data = data;
    }

    /**
     * Cria e devolve uma cópia deste objeto Historico.
     * 
     * @return Clone do objeto atual.
     */
    public Historico clone() {
        return new Historico(this);
    }

    /**
     * Compara este objeto com outro para verificar igualdade.
     * Dois objetos Historico são iguais se tiverem o mesmo nome de música
     * e a mesma data.
     * 
     * @param o Objeto a comparar.
     * @return true se forem iguais, false caso contrário.
     */
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Historico h = (Historico) o;
        return this.nomeMusica.equals(h.getNomeMusica()) &&
               this.data.equals(h.getData());
    }

    /**
     * Devolve uma representação textual deste objeto Historico.
     * 
     * @return String contendo o nome da música e a data.
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome da Música: ").append(this.nomeMusica).append("\n");
        sb.append("Data: ").append(this.data).append("\n");
        return sb.toString();
    }
}
