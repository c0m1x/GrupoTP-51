package model;
public class PremiumBase extends Free {

    public PremiumBase() {
        super();
    }

    public PremiumBase(int pontos) {
        super(pontos);
    }

    public PremiumBase(PremiumBase pb) {
        super(pb);
    }

    public int calcularPontosPorReproducao() {
        return 10;
    }

    public String toString() {
        return "Plano PremiumBase (" + pontos + " pontos)";
    }

    public String getModoReproducao() {
        return "normal"; 
    }
}