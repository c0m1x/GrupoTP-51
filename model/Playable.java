package model;
public interface Playable{
    public void reproduzirAleatorio(Utilizador utilizador);
    public void reproduzirNormal(Utilizador utilizador);
    void avancar();       
    void retroceder();
    Musica getMusicaAtual();    
}
    
