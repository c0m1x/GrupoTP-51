public class Free implements PlanoSubscricao {
    protected int pontos;

    public Free() {
        this.pontos = 0;
    }

    public Free(int pontos) {
        this.pontos = pontos;
    }

    public Free(Free f) {
        this.pontos = f.getPontos();
    }

    public int getPontos() {
        return this.pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    @Override
    public int calcularPontosPorReproducao() {
        return 5;
    }

    @Override
    public void registarReproducao() {
        this.pontos += calcularPontosPorReproducao();
    }

    @Override
    public boolean podeCriarPlaylist() {
        return false;
    }

    @Override
    public boolean podeUsarPlaylistsInteligentes() {
        return false;
    }

    public String toString() {
        return "Plano Normal (" + pontos + " pontos)";
    }
}

