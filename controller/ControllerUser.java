package controller;

import java.util.*;

import exceptions.AlbumNaoExisteException;
import exceptions.MusicaNaoExisteException;
import model.Musica;
import model.SpotifUMFacade;
import observer.*;

public class ControllerUser extends ObservableM implements ObserverM{
    private SpotifUMFacade gestor;

    public ControllerUser(SpotifUMFacade gestor) {
        this.gestor = gestor;
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("USER:")) {
            this.notificarObservers(msg.substring(5)); // remove "USER:"
        }
    }

    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> {
                if (gestor.podeUtilizadorCriarPlaylist())
                    notificarObservers("PEDIR_DADOS_CRIAR_PLAYLIST");
                else
                    notificarObservers("MSG:❌ A sua conta não permite criar playlists.");
            }
            case "2" -> notificarObservers("PEDIR_DADOS_REPRODUZIR");
            case "3" -> notificarObservers("PEDIR_DADOS_GERAR_PLAYLIST_AUTOMATICA");
            case "4" -> notificarObservers("VER_ESTATISTICAS");
            case "5" -> listarPlaylistsPrivadas();
            case "6" -> notificarObservers("PEDIR_DADOS_ADICIONAR_PLAYLIST");
            case "7" -> notificarObservers("MSG:Pontos acumulados: " + gestor.getPontosUtilizadorAtual());
            case "0" -> {
                notificarObservers("SAIR_USER");
                return true;
            }
            default -> notificarObservers("MSG:❌ Opção inválida. Tente novamente.");
        }
        return false;
    }

    public void processarCriarPlaylist(String nome, boolean publica, List<String> dadosMusicas) {
        List<Musica> musicas = new ArrayList<>();
        for (int i = 0; i < dadosMusicas.size(); i += 2) {
            try {
                Musica m = gestor.procurarMusica(dadosMusicas.get(i), dadosMusicas.get(i + 1));
                musicas.add(m);
            } catch (AlbumNaoExisteException e) {
                notificarObservers("Erro ao adicionar música: ");
            }catch (MusicaNaoExisteException e){
                notificarObservers(" Erro ao adicionar música: ");
            }
        }
        try {
            gestor.criarPlaylist(nome, musicas, publica);
            notificarObservers("MSG:✅ Playlist criada com sucesso.");
        } catch (Exception e) {
            notificarObservers("MSG:❌ Erro ao criar playlist: " + e.getMessage());
        }
    }

    public void processarAdicionarPlaylist(String nomePlaylist) {
        try {
            gestor.adicionarPlaylistDoSistemaAoUtilizador(nomePlaylist);
            notificarObservers("MSG:✅ Playlist adicionada à biblioteca.");
        } catch (IllegalArgumentException e) {
            notificarObservers("MSG:❌ Erro: " + e.getMessage());
        }
    }

    public void processarReproducao(String tipo, String id, String modo) {
        try {
            gestor.iniciarReproducao(tipo, id, modo);
            notificarObservers("REPRODUCAO_INICIADA:" + tipo + ":" + id + ":" + modo);
        } catch (Exception e) {
            notificarObservers("MSG:❌ Erro ao reproduzir: " + e.getMessage());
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

    public void listarPlaylistsPrivadas() {
        gestor.listarPlaylistsPrivadas();

    }
}