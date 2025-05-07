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
            case "1" -> notificarObservers("MUSICAS_MAIS_OUVIDAS");
            case "2" -> notificarObservers("PEDIR_DADOS_PLAYLIST");
            case "3" -> notificarObservers("LISTAR_UTILIZADORES");
            case "4" -> notificarObservers("LISTAR_ALBUNS");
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
    
}
