package controller;

import java.util.*;
import view.StatsView;
import model.SpotifUMFacade;
import observer.*;
import exceptions.*;

/**
 * Classe ControllerAdmin responsável pelo controlo das operações
 * e interações específicas do modo administrador na aplicação SpotifUM.
 * Implementa os padrões Observer e Observable para comunicar com a view e o modelo.
 */
public class ControllerAdmin extends ObservableM implements ObserverM {
    private SpotifUMFacade gestor;

    /**
     * Construtor do ControllerAdmin.
     * Inicializa o gestor (modelo) e regista-se como observador do mesmo.
     *
     * @param gestor Instância do modelo SpotifUMFacade
     */
    public ControllerAdmin(SpotifUMFacade gestor) {
        this.gestor = gestor;
        this.gestor.adicionarObserver(this);
    }

    /**
     * Método invocado quando o gestor notifica alterações.
     * Filtra as mensagens que começam por "ADMIN:" e notifica os seus próprios observadores
     * com a mensagem sem o prefixo.
     *
     * @param source Fonte da notificação (normalmente o modelo)
     * @param dados Dados enviados na notificação (espera-se uma String)
     */
    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("ADMIN:")) {
            this.notificarObservers(msg.substring(6));
        }
    }

    /**
     * Método para iniciar a view de estatísticas do administrador.
     * Cria a view StatsView com um ControllerStats associado e inicia o seu menu.
     */
    public void iniciarViewStats() {
        boolean viewIniciada = false;
        if(!viewIniciada){
            StatsView view = new StatsView(new ControllerStats(gestor));
            view.correrMenu();
            viewIniciada = true;
        }
    }

    /**
     * Processa a escolha do utilizador no menu de administrador,
     * notificando os observadores com mensagens correspondentes às opções.
     *
     * @param escolha String com a opção escolhida
     * @return true se a opção for sair ("0"), false caso contrário
     */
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

    /**
     * Processa a criação de um álbum, delegando a tarefa ao gestor.
     * Notifica os observadores em caso de exceção indicando que o álbum já existe.
     *
     * @param nomeAlbum Nome do álbum a criar
     * @param artista Nome do artista do álbum
     * @param dadosMusicas Lista contendo os dados das músicas do álbum
     * @throws ErroGuardarFicheiroException Exceção lançada em caso de erro ao guardar os dados
     */
    public void processarCriarAlbum(String nomeAlbum, String artista, List<List<String>> dadosMusicas) throws ErroGuardarFicheiroException {
        try {
            gestor.criarAlbum(nomeAlbum, artista, dadosMusicas);
        } catch (AlbumExisteException e) {
            notificarObservers("Album já existe");
        }
    }

    /**
     * Processa a criação de uma playlist pública pelo administrador,
     * delegando a tarefa ao gestor e tratando exceções específicas.
     *
     * @param nome Nome da playlist a criar
     * @param musicasRef Lista de referências às músicas que compõem a playlist
     * @throws ErroGuardarFicheiroException Exceção lançada em caso de erro ao guardar os dados
     */
    public void processarCriarPlaylist(String nome, List<List<String>> musicasRef) throws ErroGuardarFicheiroException {
        try {
            gestor.criarPlaylistPublicaAdmin(nome, musicasRef);
        } catch (PlaylistErroException e) {
            notificarObservers("PLAYLIST_ERRO");
        } catch (AlbumNaoExisteException e) {
            notificarObservers("ALBUM_NAO_ENCONTRADO");
        } catch (MusicaNaoExisteException e) {
            notificarObservers("MUSICA_NAO_ENCONTRADA");
        }
    }

    /**
     * Solicita ao gestor a listagem de todos os utilizadores registados.
     */
    public void listarUtilizadores() {
         gestor.listarUtilizadores();
    }

    /**
     * Solicita ao gestor a listagem de todos os álbuns disponíveis.
     */
    public void listarAlbuns() {
         gestor.listarAlbuns();
    }

    /**
     * Solicita ao gestor a listagem de todas as playlists disponíveis.
     */
    public void listarPlaylists() {
        gestor.listarPlaylists();
    }
}
