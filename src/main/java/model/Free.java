package model;
public class Free extends PlanoSubscricao {
    
    public Free() {
        super();
    }
    
    public Free(int pontos) {
        super(pontos);
    }
    
    public Free(Free f) {
        super(f);
    }
    
    public int calcularPontosPorReproducao() {
        return 5;
    }

    public boolean podeUsarPlaylistsInteligentes() {
        return false;
    }

    public String toString() {
        return "Plano Normal (" + pontos + " pontos)";
    }

    public String getModoReproducao() {
        return "aleatorio"; 
    }
}