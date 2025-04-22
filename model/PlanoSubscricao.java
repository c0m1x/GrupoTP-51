import java.io.Serializable;

public interface PlanoSubscricao extends Serializable{
    int calcularPontosPorReproducao();
    void registarReproducao(); // para atualizar os pontos, se necessário
    int getPontos();
    boolean podeCriarPlaylist();
    boolean podeUsarPlaylistsInteligentes();
}
