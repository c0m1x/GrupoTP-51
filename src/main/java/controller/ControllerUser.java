package controller;

import exceptions.*;
import java.util.*;
import model.Musica;
import model.SpotifUMFacade;
import observer.*;

public class ControllerUser extends ObservableM implements ObserverM{
    private SpotifUMFacade gestor;

    public ControllerUser(SpotifUMFacade gestor) {
        this.gestor = gestor;
        this.gestor.adicionarObserver(this);
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("USER:")) {
            this.notificarObservers(msg.substring(5)); 
        }
    }

    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> {
                try {
                    if (gestor.podeUtilizadorCriarPlaylist())
                        notificarObservers("PEDIR_DADOS_CRIAR_PLAYLIST");
                } catch (UtilizadorNaoPodeCriarPlaylistException e) {
                    notificarObservers("O plano do Utilizador não lhe permite criar playlists");
                }
            }
            case "2" -> notificarObservers("PEDIR_DADOS_REPRODUZIR");
            case "3" -> notificarObservers("PEDIR_DADOS_GERAR_PLAYLIST_AUTOMATICA");
            case "4" -> listarBiblioteca();
            case "5" -> notificarObservers("PEDIR_DADOS_ADICIONAR_PLAYLIST");
            case "6" -> notificarObservers("PEDIR_DADOS_ADICIONAR_ALBUM");
            case "7" -> {
                try {
                    notificarObservers("Pontos acumulados: " + gestor.getPontosUtilizadorAtual());
                } catch (UtilizadorNaoExisteException e) {
                    notificarObservers("Nenhum utilizador com sessão iniciada.");
                }
            }
            case "0" -> {
                notificarObservers("SAIR_USER");
                return true;
            }
            default -> notificarObservers("OPCAO_INVALIDA_USER");
        }
        return false;
    }

    public void processarCriarPlaylist(String nome, boolean publica, List<String> dadosMusicas) throws ErroGuardarFicheiroException {
        try {
            gestor.criarPlaylist(nome, dadosMusicas, publica);
        } catch (PlanoSoPermiteCriarPlaylistsPrivadasException e) {
            notificarObservers("A playlist será criada como privada, pois o plano não permite públicas.");
        } catch (AlbumNaoExisteException | MusicaNaoExisteException e) {
            notificarObservers("Erro ao adicionar música: " + e.getMessage());
        } catch (PlaylistErroException e) {
            notificarObservers("Erro ao criar playlist: " + e.getMessage());
        } catch (PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
            notificarObservers("A playlist será criada como privada, pois o plano não permite públicas.");
        }
    }

    public void processarAdicionarPlaylist(String nomePlaylist) throws ErroGuardarFicheiroException {
        try {
            gestor.adicionarPlaylistDoSistemaAoUtilizador(nomePlaylist);
        } catch (PlaylistNaoExisteException e) {
            notificarObservers("Playlist não existe no sistema: " + e.getMessage());
        } catch (PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
            notificarObservers("Apenas utilizadores premium podem adicionar playlists do sistema.");
        } catch (PlaylistErroException e) {
            notificarObservers("Erro ao adicionar playlist: " + e.getMessage());
        }
    }

    public void processarAdicionarAlbum(String nomeAlbum) throws ErroGuardarFicheiroException {
        try {
            gestor.adicionarAlbumABiblioteca(nomeAlbum);
        } catch (AlbumNaoExisteException e) {
            notificarObservers("Album não existe no sistema: " + e.getMessage());
        } catch (PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
            notificarObservers("Apenas utilizadores premium podem adicionar playlists do sistema.");
        } catch (AlbumExisteException e) {
            notificarObservers("Álbum já existe na biblioteca.");
        }
    }

    public void processarReproducao(String tipo, String id, String modo) {
        try {
            gestor.iniciarReproducao(tipo, id, modo);
            notificarObservers("REPRODUCAO_INICIADA:" + tipo + ":" + id + ":" + modo);
        } catch (AlbumNaoExisteException e) {
            notificarObservers("Album não existe");
        }catch(MusicaNaoExisteException e){
            notificarObservers("Musica não existe");
        }catch(PlaylistNaoExisteException e){
            notificarObservers("Playlist nao exxiste exception");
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

    public void listarBiblioteca() {
        gestor.listarBiblioteca();

    }

    public String getNomeMusicaAtual() {
        return gestor.getNomeMusicaAtual();
    }

    public String getLetraMusicaAtual() {
        return gestor.getLetraMusicaAtual();
    }

    public boolean musicaAtualEhExplicita() {
        return gestor.musicaAtualEhExplicita();
    }

    public boolean musicaAtualEhMultimedia() {
        return gestor.musicaAtualEhMultimedia();
    }

    public String getLinkMusicaAtual() {
        return gestor.getLinkMusicaAtual();
    }

    public boolean musicaEstaNosFavoritos() {
        return gestor.musicaEstaNosFavoritos();
    }
    
    public void alternarFavorito() throws ErroGuardarFicheiroException{
        gestor.adicionarOuRemoverFavorito();
    }
    
}