package controller;

import java.time.LocalDate;

import model.SpotifUMFacade;
import observer.*;

public class ControllerStats extends ObservableM implements ObserverM{
    private SpotifUMFacade gestor;

    public ControllerStats(SpotifUMFacade gestor){
        this.gestor = gestor;
        this.gestor.adicionarObserver(this);
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("STATS:")) {
            this.notificarObservers(msg.substring(6));
        }
    }


    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> notificarObservers("MUSICA_MAIS_OUVIDA");
            case "2" -> notificarObservers("ARTISTA_MAIS_OUVIDO");
            case "3" -> notificarObservers("UTILIZADOR_MAIS_MUSICAS_OUVIDAS"); 
            case "4" -> notificarObservers("UTILIZADOR_MAIS_PONTOS");
            case "5" -> notificarObservers("GENERO_MAIS_REPRODUZIDO");
            case "6" -> notificarObservers("PLAYLISTS_PUBLICAS");
            case "7" -> notificarObservers("UTILIZADOR_PLAYLISTS");
            case "0" -> {
                notificarObservers("VOLTAR_MENU_ADMIN"); 
                return true;
            }
            default -> notificarObservers("OPCAO_INVALIDA_STATS"); 
        }
        return false;
    }
    

    public void mostrarMusicaMaisOuvida() {
        String nome = gestor.musicaMaisReproduzida();
    
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Ainda não existem músicas reproduzidas.");
        }
    }

    public void mostrarArtistaMaisOuvido() {
        String nome = gestor.interpreteMaisOuvido();
    
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem artistas");
        }
    }
    
    public void mostrarGeneroMaisReproduzido(){
        String nome = gestor.generoMaisOuvido();

        if(nome != null){
            notificarObservers(nome);
        } else{
            notificarObservers("Não existe género");
        }
    }

    public void mostrarUtilizadorMaisPontos(){
        String nome = gestor.utilizadorMaisPontos();
    
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem utilizadores");
        }
    }

    public void mostrarPlaylistsPublicas() {
        String numero = String.valueOf(gestor.numeroDePlaylists());
        notificarObservers(numero); 
    }

    public void mostrarUtilizadorMaisPlaylists(){
        String nome = gestor.utilizadorMaisPlaylists();
        
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem utilizadores");
        }
    }

    public void mostrarUtilizadorMaisMusicasOuvidas(LocalDate d1, LocalDate d2){
        String nome = gestor.utilizadorMaisAtivo(d1,d2);
        
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem utilizadores");
        }
    }
    
}
