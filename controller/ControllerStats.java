package controller;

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
            case "3" -> notificarObservers("UTILIZADOR_MAIS_PONTOS");
            case "6" -> notificarObservers("PLAYLISTS_PUBLICAS");
            case "5" -> notificarObservers("LISTAR_PLAYLISTS");
            case "0" -> {
                notificarObservers("SAIR_ADMIN");
                return true;
            }
            default -> notificarObservers("OPCAO_INVALIDA_ADMIN");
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
    
}
