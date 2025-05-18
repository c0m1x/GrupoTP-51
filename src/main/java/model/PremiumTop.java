package model;

/**
 * Classe que representa o plano PremiumTop, que é uma extensão do PremiumBase.
 * Este plano começa com 100 pontos e calcula os pontos por reprodução baseado em 2.5% dos pontos atuais.
 * Permite usar playlists inteligentes e tem modo de reprodução "normal".
 */
public class PremiumTop extends PremiumBase {

    /**
     * Construtor padrão que inicializa o plano com 100 pontos.
     */
    public PremiumTop() {
        super(100); // 100 pontos iniciais por adesão
    }

    /**
     * Construtor de cópia que cria um novo objeto a partir de outro PremiumTop.
     * 
     * @param pt Objeto PremiumTop a copiar.
     */
    public PremiumTop(PremiumTop pt) {
        super(pt);
    }

    /**
     * Calcula os pontos ganhos por reprodução neste plano.
     * O cálculo é 2.5% do total atual de pontos, arredondado para o inteiro mais próximo.
     * 
     * @return Número de pontos ganhos.
     */
    public int calcularPontosPorReproducao() {
        return (int) Math.round(this.pontos * 0.025);
    }

    /**
     * Indica se o usuário pode usar playlists inteligentes neste plano.
     * 
     * @return true, pois o plano PremiumTop permite usar playlists inteligentes.
     */
    public boolean podeUsarPlaylistsInteligentes() {
        return true;
    }

    /**
     * Representação textual do objeto PremiumTop.
     * 
     * @return String que descreve o plano e os pontos atuais.
     */
    public String toString() {
        return "Plano PremiumTop (" + pontos + " pontos)";
    }

    /**
     * Obtém o modo de reprodução do plano.
     * 
     * @return A string "normal".
     */
    public String getModoReproducao() {
        return "normal";
    }
}
