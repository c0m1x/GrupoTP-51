package model;

/**
 * Classe que representa o plano PremiumBase, que herda da classe Free.
 * Este plano concede 10 pontos por reprodução e tem modo de reprodução "normal".
 */
public class PremiumBase extends Free {

    /**
     * Construtor padrão que chama o construtor da superclasse Free.
     */
    public PremiumBase() {
        super();
    }

    /**
     * Construtor que recebe os pontos iniciais e chama o construtor da superclasse.
     * 
     * @param pontos Pontos iniciais do plano.
     */
    public PremiumBase(int pontos) {
        super(pontos);
    }

    /**
     * Construtor de cópia que cria um novo objeto a partir de outro PremiumBase.
     * 
     * @param pb Objeto PremiumBase a copiar.
     */
    public PremiumBase(PremiumBase pb) {
        super(pb);
    }

    /**
     * Calcula os pontos ganhos por reprodução neste plano.
     * 
     * @return Número de pontos ganhos (10).
     */
    public int calcularPontosPorReproducao() {
        return 10;
    }

    /**
     * Representação textual do objeto PremiumBase.
     * 
     * @return String que descreve o plano e os pontos atuais.
     */
    public String toString() {
        return "Plano PremiumBase (" + pontos + " pontos)";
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
