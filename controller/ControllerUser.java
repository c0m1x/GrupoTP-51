package controller;

import java.util.ArrayList;
import java.util.List;
import view.*;
import model.Musica;
import model.SpotifUMFacade;
import observer.*;

public class ControllerUser extends ObservableM {
    private SpotifUMFacade gestor;

    public ControllerUser(SpotifUMFacade gestor) {
        this.gestor = gestor;
    }

    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> {
                if (gestor.podeUtilizadorCriarPlaylist()) {
                    notificarObservers("CRIAR_PLAYLIST_USER");
                } else {
                    notificarObservers("ERRO_CRIAR_PLAYLIST_USER");
                }
            }
            case "2" -> notificarObservers("REPRODUZIR_CONTEUDO");
            case "3" -> notificarObservers("GERAR_PLAYLIST_AUTOMATICA");
            case "4" -> notificarObservers("VER_ESTATISTICAS");
            case "5" -> notificarObservers("LISTAR_PLAYLISTS_PRIVADAS");
            case "6" -> notificarObservers("ADICIONAR_PLAYLIST_BIBLIOTECA");
            case "7" -> {
                int pontos = gestor.getPontosUtilizadorAtual();
                notificarObservers("PONTOS_USER:" + pontos);
            }
            case "0" -> {
                notificarObservers("SAIR_USER");
                return true;
            }
            default -> notificarObservers("OPCAO_INVALIDA_USER");
        }
        return false;
    }

    public void processarCriarPlaylist(String nome, boolean publica, List<String> dadosMusicas) {
        List<Musica> musicas = new ArrayList<>();
        for (int i = 0; i < dadosMusicas.size(); i += 2) {
            try {
                Musica m = gestor.procurarMusica(dadosMusicas.get(i), dadosMusicas.get(i + 1));
                musicas.add(m);
            } catch (IllegalArgumentException e) {
                notificarObservers("⚠️ Erro ao adicionar música: " + e.getMessage());
            }
        }

        try {
            gestor.criarPlaylist(nome, musicas, publica);
            notificarObservers("✅ Playlist criada com sucesso.");
        } catch (Exception e) {
            notificarObservers("❌ Erro ao criar playlist: " + e.getMessage());
        }
    }

    public Musica procurarMusica(String album, String nome) {
        return gestor.procurarMusica(album, nome);
    }

    public void processarAdicionarPlaylist(String nomePlaylist) {
        try {
            gestor.adicionarPlaylistDoSistemaAoUtilizador(nomePlaylist);
            notificarObservers("✅ Playlist adicionada à biblioteca.");
        } catch (IllegalArgumentException e) {
            notificarObservers("❌ Erro: " + e.getMessage());
        }
    }

    public void processarReproducao(String tipo, String id, String modo) {
        try {
            gestor.iniciarReproducao(tipo, id, modo);
            notificarObservers("REPRODUCAO_INICIADA");
        } catch (Exception e) {
            notificarObservers("❌ Erro ao reproduzir: " + e.getMessage());
        }
    }

    public Musica getMusicaAtual() {
        return gestor.getMusicaAtual();
    }

    public void avancarMusica() {
        gestor.avancarMusica();
    }

    public void retrocederMusica() {
        gestor.retrocederMusica();
    }

    public boolean utilizadorEhFree() {
        return gestor.getUtilizadorAtual().isFree();
    }

    public String modoReproducaoDefault() {
        return gestor.getUtilizadorAtual().getPlano().getModoReproducao();
    }

    public void listarPlaylistsPrivadas(){
        listarPlaylistsPrivadas();
    }

    public void adicionarPlaylistDoSistemaAoUtilizador(String nome) {
        gestor.adicionarPlaylistDoSistemaAoUtilizador(nome); 
        notificarObservers("✅ Playlist automática criada.");
    }
}