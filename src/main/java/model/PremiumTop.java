package model;
public class PremiumTop extends PremiumBase {

    public PremiumTop() {
        super(100); // 100 pontos iniciais por adesão
    }

    public PremiumTop(PremiumTop pt) {
        super(pt);
    }

    public int calcularPontosPorReproducao() {
        return (int) Math.round(this.pontos * 0.025);
    }

    public boolean podeUsarPlaylistsInteligentes() {
        return true;
    }

    public String toString() {
        return "Plano PremiumTop (" + pontos + " pontos)";
    }

    public String getModoReproducao() {
        return "normal";
    }
}