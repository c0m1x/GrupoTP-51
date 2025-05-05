package controller;

import java.util.*;
import model.Musica;
import model.SpotifUMFacade;
import observer.*;
import view.AdminView;

public class ControllerAdmin extends ObservableM {
    private SpotifUMFacade gestor;

    public ControllerAdmin(SpotifUMFacade gestor) {
        this.gestor = gestor;
    }

    public void iniciarView() {
        AdminView view = new AdminView(this);
        view.correrMenu();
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
            notificarObservers("✅ Álbum criado com sucesso.");
        } catch (Exception e) {
            notificarObservers("❌ Erro ao adicionar álbum: " + e.getMessage());
        }
    }

    public void processarCriarPlaylist(String nome, List<Musica> musicas) {
        try {
            gestor.criarPlaylistPublicaAdmin(nome, musicas);
            notificarObservers("✅ Playlist criada com sucesso.");
        } catch (Exception e) {
            notificarObservers("❌ Erro ao criar playlist: " + e.getMessage());
        }
    }

    public Musica procurarMusica(String album, String titulo) {
        return gestor.procurarMusica(album, titulo);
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
