package model;
import java.io.Serializable;


public abstract class PlanoSubscricao implements Serializable {
    protected int pontos;

    public PlanoSubscricao() {
        this.pontos = 0;
    }

    public PlanoSubscricao(int pontos) {
        this.pontos = pontos;
    }

    public PlanoSubscricao(PlanoSubscricao plano) {
        this.pontos = plano.getPontos();
    }


    public int getPontos() {
        return this.pontos;
    }


    protected void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public void registarReproducao() {
        this.pontos += calcularPontosPorReproducao();
    }

    public abstract int calcularPontosPorReproducao();
    public abstract boolean podeUsarPlaylistsInteligentes();
    public abstract String getModoReproducao();
}
