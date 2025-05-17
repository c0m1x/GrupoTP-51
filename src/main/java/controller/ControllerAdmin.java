package controller;

import java.util.*;
import view.StatsView;
import model.SpotifUMFacade;
import observer.*;
import exceptions.*;

public class ControllerAdmin extends ObservableM implements ObserverM{
    private SpotifUMFacade gestor;

    public ControllerAdmin(SpotifUMFacade gestor) {
        this.gestor = gestor;
        this.gestor.adicionarObserver(this);
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("ADMIN:")) {
            this.notificarObservers(msg.substring(6)); // remove "ADMIN:"
        }
    }

    public void iniciarViewStats() {
        boolean viewIniciada = false;
        if(!viewIniciada){
            StatsView view = new StatsView(new ControllerStats(gestor));
            view.correrMenu();
            viewIniciada = true;
        }
    }
    

    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> notificarObservers("PEDIR_DADOS_ALBUM");
            case "2" -> notificarObservers("PEDIR_DADOS_PLAYLIST");
            case "3" -> notificarObservers("LISTAR_UTILIZADORES");
            case "4" -> notificarObservers("LISTAR_ALBUNS");
            case "5" -> notificarObservers("LISTAR_PLAYLISTS");
            case "6" -> notificarObservers("MENU_ESTATISTICAS");
            case "0" -> {
                notificarObservers("SAIR_ADMIN");
                return true;
            }
            default -> notificarObservers("OPCAO_INVALIDA_ADMIN");
        }
        return false;
    }

    public void processarCriarAlbum(String nomeAlbum, String artista, List<List<String>> dadosMusicas) throws ErroGuardarFicheiroException {
        try {
            gestor.criarAlbum(nomeAlbum, artista, dadosMusicas);
        } catch (AlbumExisteException e) {
            notificarObservers("❌ " + e.getMessage());
        }
    }
    

    public void processarCriarPlaylist(String nome, List<List<String>> musicasRef) throws ErroGuardarFicheiroException {
        try {
            gestor.criarPlaylistPublicaAdmin(nome, musicasRef);
        } catch (PlaylistErroException e) {
            notificarObservers("PLAYLIST_ERRO");
        }catch(AlbumNaoExisteException e){
            notificarObservers("ALBUM_NAO_ENCONTRADO");
        }catch(MusicaNaoExisteException e){
            notificarObservers("MUSICA_NAO_ENCONTRADA");
        }
    }

    public void listarUtilizadores() {
         gestor.listarUtilizadores();
    }

    public void listarAlbuns() {
         gestor.listarAlbuns();
    }

    public void listarPlaylists() {
        gestor.listarPlaylists();
    }
}
