package controller;

import java.time.LocalDate;

import model.SpotifUMFacade;
import observer.*;

/**
 * Classe responsável por gerir as estatísticas da aplicação.
 * Atua como intermediária entre a camada de visualização e o modelo (SpotifUMFacade),
 * fornecendo funcionalidades para consultar diversas estatísticas do sistema.
 * 
 * Esta classe também atua como Observer, reagindo a notificações do modelo.
 */
public class ControllerStats extends ObservableM implements ObserverM {
    private SpotifUMFacade gestor;

    /**
     * Construtor do ControllerStats.
     *
     * @param gestor Instância da fachada que fornece acesso às funcionalidades principais do sistema.
     */
    public ControllerStats(SpotifUMFacade gestor) {
        this.gestor = gestor;
        this.gestor.adicionarObserver(this);
    }

    /**
     * Método chamado sempre que o modelo notifica os observers.
     *
     * @param source Fonte da notificação.
     * @param dados Dados enviados na notificação.
     */
    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg && msg.startsWith("STATS:")) {
            this.notificarObservers(msg.substring(6));
        }
    }

    /**
     * Processa a opção escolhida pelo utilizador.
     *
     * @param escolha Código da opção selecionada.
     * @return true se a opção for para sair do menu, false caso contrário.
     */
    public boolean escolherOpcao(String escolha) {
        switch (escolha) {
            case "1" -> notificarObservers("MUSICA_MAIS_OUVIDA");
            case "2" -> notificarObservers("ARTISTA_MAIS_OUVIDO");
            case "3" -> notificarObservers("UTILIZADOR_MAIS_MUSICAS_OUVIDAS"); 
            case "4" -> notificarObservers("UTILIZADOR_MAIS_PONTOS");
            case "5" -> notificarObservers("GENERO_MAIS_REPRODUZIDO");
            case "6" -> notificarObservers("PLAYLISTS_PUBLICAS");
            case "7" -> notificarObservers("UTILIZADOR_PLAYLISTS");
            case "0" -> {
                notificarObservers("VOLTAR_MENU_ADMIN"); 
                return true;
            }
            default -> notificarObservers("OPCAO_INVALIDA_STATS"); 
        }
        return false;
    }

    /**
     * Notifica o nome da música mais ouvida no sistema.
     */
    public void mostrarMusicaMaisOuvida() {
        String nome = gestor.musicaMaisReproduzida();
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Ainda não existem músicas reproduzidas.");
        }
    }

    /**
     * Notifica o nome do artista mais ouvido no sistema.
     */
    public void mostrarArtistaMaisOuvido() {
        String nome = gestor.interpreteMaisOuvido();
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem artistas");
        }
    }

    /**
     * Notifica o nome do género musical mais reproduzido.
     */
    public void mostrarGeneroMaisReproduzido() {
        String nome = gestor.generoMaisOuvido();
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existe género");
        }
    }

    /**
     * Notifica o nome do utilizador com mais pontos acumulados.
     */
    public void mostrarUtilizadorMaisPontos() {
        String nome = gestor.utilizadorMaisPontos();
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem utilizadores");
        }
    }

    /**
     * Notifica o número de playlists públicas disponíveis no sistema.
     */
    public void mostrarPlaylistsPublicas() {
        String numero = String.valueOf(gestor.numeroDePlaylists());
        notificarObservers(numero); 
    }

    /**
     * Notifica o nome do utilizador com mais playlists criadas.
     */
    public void mostrarUtilizadorMaisPlaylists() {
        String nome = gestor.utilizadorMaisPlaylists();
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem utilizadores");
        }
    }

    /**
     * Notifica o utilizador que ouviu mais músicas dentro de um intervalo de datas.
     *
     * @param d1 Data de início do intervalo.
     * @param d2 Data de fim do intervalo.
     */
    public void mostrarUtilizadorMaisMusicasOuvidas(LocalDate d1, LocalDate d2) {
        String nome = gestor.utilizadorMaisAtivo(d1, d2);
        if (nome != null) {
            notificarObservers(nome);
        } else {
            notificarObservers("Não existem utilizadores");
        }
    }
}
