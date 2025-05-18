package model;

/**
 * Interface que define comportamentos para reprodução de música,
 * incluindo métodos para reprodução aleatória, normal, avançar,
 * retroceder e obter a música atual.
 */
public interface Playable {
    
    /**
     * Reproduz música de forma aleatória para o utilizador indicado.
     * 
     * @param utilizador Utilizador para quem a música será reproduzida.
     */
    public void reproduzirAleatorio(Utilizador utilizador);
    
    /**
     * Reproduz música de forma normal para o utilizador indicado.
     * 
     * @param utilizador Utilizador para quem a música será reproduzida.
     */
    public void reproduzirNormal(Utilizador utilizador);
    
    /**
     * Avança para a próxima música para o utilizador indicado.
     * 
     * @param utilizador Utilizador que controla a reprodução.
     */
    void avancar(Utilizador utilizador);
    
    /**
     * Retrocede para a música anterior para o utilizador indicado.
     * 
     * @param utilizador Utilizador que controla a reprodução.
     */
    void retroceder(Utilizador utilizador);
    
    /**
     * Obtém a música que está atualmente a ser reproduzida.
     * 
     * @return Música atual.
     */
    Musica getMusicaAtual();
}
