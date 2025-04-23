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

    @Override
    public int calcularPontosPorReproducao() {
        return 10;
    }

    @Override
    public boolean podeCriarPlaylist() {
        return true;
    }

    @Override
    public boolean podeUsarPlaylistsInteligentes() {
        return false;
    }

    @Override
    public void registarReproducao() {
        this.pontos += calcularPontosPorReproducao();
    }

    public String toString() {
        return "Plano PremiumBase (" + pontos + " pontos)";
    }
}
