package controller;

import java.util.*;

import model.Musica;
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
        // Verifica se a notificação é do modelo e repassa à sua própria view
        if (source == gestor && dados instanceof String msg) {
            this.notificarObservers(msg); // Notifica a view associada ao ControllerAdmin
        }
    }

    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> notificarObservers("PEDIR_DADOS_ALBUM");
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

    public void processarCriarAlbum(String nomeAlbum, String artista, List<Musica> musicas) {
        try {
            gestor.criarAlbum(nomeAlbum, artista, musicas);
        } catch (AlbumExisteException e) {
            notificarObservers("Album existe");
        }
    }

    public void processarCriarPlaylist(String nome, List<Musica> musicas) {
        try {
            gestor.criarPlaylistPublicaAdmin(nome, musicas);
        } catch (PlaylistErroException e) {
            notificarObservers(" Erro ao criar playlist");
        }
    }

    public Musica procurarMusica(String album, String titulo) {
        try {
            return gestor.procurarMusica(album, titulo);
        } catch (AlbumNaoExisteException e) {
            notificarObservers("ALBUM_NAO_ENCONTRADO");
        } catch (MusicaNaoExisteException e) {
            notificarObservers("MUSICA_NAO_ENCONTRADA");
        }
        return null;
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
