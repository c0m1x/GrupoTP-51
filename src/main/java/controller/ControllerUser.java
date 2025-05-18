package controller;

import exceptions.*;
import java.util.*;
import model.Musica;
import model.SpotifUMFacade;
import observer.*;

/**
 * Classe responsável por gerir as ações do utilizador na aplicação SpotifUM.
 * Atua como controlador entre a interface de utilizador e a lógica de negócio,
 * utilizando o padrão Observer para comunicar com a interface.
 */
public class ControllerUser extends ObservableM implements ObserverM {

    private SpotifUMFacade gestor;

    /**
     * Construtor da classe ControllerUser.
     * @param gestor Instância da fachada da aplicação (SpotifUMFacade).
     */
    public ControllerUser(SpotifUMFacade gestor) {
        this.gestor = gestor;
        this.gestor.adicionarObserver(this);
    }

    /**
     * Método chamado quando há uma notificação do modelo.
     * @param source Fonte da notificação.
     * @param dados Mensagem recebida.
     */
    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("USER:")) {
            this.notificarObservers(msg.substring(5)); 
        }
    }

    /**
     * Processa a opção escolhida pelo utilizador no menu principal.
     * @param escolha Opção escolhida.
     * @return true se a opção for sair, false caso contrário.
     */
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

    /**
     * Processa a criação de uma nova playlist.
     * @param nome Nome da playlist.
     * @param publica Se a playlist será pública.
     * @param dadosMusicas Lista de identificadores de músicas.
     * @throws ErroGuardarFicheiroException Se houver erro ao guardar os dados.
     */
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

    /**
     * Adiciona uma playlist do sistema à biblioteca do utilizador.
     * @param nomePlaylist Nome da playlist.
     * @throws ErroGuardarFicheiroException Se houver erro ao guardar os dados.
     */
    public void processarAdicionarPlaylist(String nomePlaylist) throws ErroGuardarFicheiroException {
        try {
            gestor.adicionarPlaylistDoSistemaAoUtilizador(nomePlaylist);
        } catch (PlaylistNaoExisteException e) {
            notificarObservers("Playlist não existe no sistema");
        } catch (PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
            notificarObservers("Apenas utilizadores premium podem adicionar playlists do sistema.");
        } catch (PlaylistErroException e) {
            notificarObservers("Erro ao adicionar playlist");
        }
    }

    /**
     * Adiciona um álbum à biblioteca do utilizador.
     * @param nomeAlbum Nome do álbum.
     * @throws ErroGuardarFicheiroException Se houver erro ao guardar os dados.
     */
    public void processarAdicionarAlbum(String nomeAlbum) throws ErroGuardarFicheiroException {
        try {
            gestor.adicionarAlbumABiblioteca(nomeAlbum);
        } catch (AlbumNaoExisteException e) {
            notificarObservers("Album não existe no sistema");
        } catch (PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException e) {
            notificarObservers("Apenas utilizadores premium podem adicionar playlists do sistema.");
        } catch (AlbumExisteException e) {
            notificarObservers("Álbum já existe na biblioteca.");
        }
    }

    /**
     * Inicia a reprodução de uma música, álbum ou playlist.
     * @param tipo Tipo de conteúdo (musica, album, playlist).
     * @param id Identificador do conteúdo.
     * @param modo Modo de reprodução.
     */
    public void processarReproducao(String tipo, String id, String modo) {
        try {
            gestor.iniciarReproducao(tipo, id, modo);
            notificarObservers("REPRODUCAO_INICIADA:" + tipo + ":" + id + ":" + modo);
        } catch (AlbumNaoExisteException e) {
            notificarObservers("Album não existe");
        } catch (MusicaNaoExisteException e) {
            notificarObservers("Musica não existe");
        } catch (PlaylistNaoExisteException e) {
            notificarObservers("Playlist nao existe exception");
        }
    }

    /** @return A música atualmente em reprodução. */
    public Musica getMusicaAtual() {
        return gestor.getMusicaAtual();
    }

    /** Avança para a próxima música. */
    public void avancarMusica() {
        gestor.avancarMusica();
    }

    /** Retrocede para a música anterior. */
    public void retrocederMusica() {
        gestor.retrocederMusica();
    }

    /** @return true se o utilizador atual for do plano Free. */
    public boolean utilizadorEhFree() {
        return gestor.getUtilizadorAtual().isFree();
    }

    /** @return O modo de reprodução padrão do plano do utilizador. */
    public String modoReproducaoDefault() {
        return gestor.getUtilizadorAtual().getPlano().getModoReproducao();
    }

    /** Lista a biblioteca do utilizador. */
    public void listarBiblioteca() {
        gestor.listarBiblioteca();
    }

    /** @return Nome da música atual. */
    public String getNomeMusicaAtual() {
        return gestor.getNomeMusicaAtual();
    }

    /** @return Letra da música atual. */
    public String getLetraMusicaAtual() {
        return gestor.getLetraMusicaAtual();
    }

    /** @return true se a música atual for explícita. */
    public boolean musicaAtualEhExplicita() {
        return gestor.musicaAtualEhExplicita();
    }

    /** @return true se a música atual for multimídia (vídeo). */
    public boolean musicaAtualEhMultimedia() {
        return gestor.musicaAtualEhMultimedia();
    }

    /** @return Link de vídeo da música atual, se for multimídia. */
    public String getLinkMusicaAtual() {
        return gestor.getLinkMusicaAtual();
    }

    /** @return true se a música atual estiver nos favoritos do utilizador. */
    public boolean musicaEstaNosFavoritos() {
        return gestor.musicaEstaNosFavoritos();
    }

    /**
     * Adiciona ou remove a música atual dos favoritos do utilizador.
     * @throws ErroGuardarFicheiroException Se houver erro ao guardar os dados.
     */
    public void alternarFavorito() throws ErroGuardarFicheiroException {
        gestor.adicionarOuRemoverFavorito();
    }
}