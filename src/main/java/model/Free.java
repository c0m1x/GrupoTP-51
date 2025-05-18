package model;

/**
 * Representa o plano de subscrição Free (normal) do utilizador.
 * Define o comportamento específico deste plano, como pontos por reprodução,
 * acesso a playlists inteligentes e modo de reprodução.
 */
public class Free extends PlanoSubscricao {
    
    /**
     * Construtor vazio que inicializa o plano Free com os valores padrão.
     */
    public Free() {
        super();
    }
    
    /**
     * Construtor que inicializa o plano Free com um determinado número de pontos.
     * 
     * @param pontos Pontos iniciais do plano.
     */
    public Free(int pontos) {
        super(pontos);
    }
    
    /**
     * Construtor de cópia que cria uma nova instância do plano Free
     * copiando os valores de outro plano Free.
     * 
     * @param f Plano Free a copiar.
     */
    public Free(Free f) {
        super(f);
    }
    
    /**
     * Calcula os pontos ganhos por cada reprodução no plano Free.
     * 
     * @return Número fixo de pontos ganhos (5).
     */
    public int calcularPontosPorReproducao() {
        return 5;
    }

    /**
     * Indica se o utilizador com plano Free pode usar playlists inteligentes.
     * 
     * @return false, pois plano Free não permite playlists inteligentes.
     */
    public boolean podeUsarPlaylistsInteligentes() {
        return false;
    }

    /**
     * Retorna uma representação textual do plano Free com o número de pontos.
     * 
     * @return String representando o plano.
     */
    public String toString() {
        return "Plano Normal (" + pontos + " pontos)";
    }

    /**
     * Retorna o modo de reprodução padrão do plano Free.
     * 
     * @return String "aleatorio" indicando modo aleatório.
     */
    public String getModoReproducao() {
        return "aleatorio"; 
    }
}
