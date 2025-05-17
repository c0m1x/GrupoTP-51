package model;
public interface Playable{
    public void reproduzirAleatorio(Utilizador utilizador);
    public void reproduzirNormal(Utilizador utilizador);
    void avancar(Utilizador utilizador);       
    void retroceder(Utilizador utilizador);
    Musica getMusicaAtual();    
}
    
