package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import exceptions.*;

/**
 * Classe que representa um utilizador do sistema.
 * Implementa Serializable para permitir serialização dos objetos.
 */
public class Utilizador implements Serializable {

    /** Nome do utilizador */
    private String nome;

    /** Email do utilizador */
    private String email;

    /** Morada do utilizador */
    private String morada;

    /** Plano de subscrição do utilizador */
    private PlanoSubscricao plano;

    /** Biblioteca de conteúdos do utilizador (playlists, álbuns, favoritos) */
    private Biblioteca biblioteca;

    /** Histórico de músicas reproduzidas pelo utilizador */
    private List<Historico> historico;

    /**
     * Construtor padrão, inicializa com valores vazios e biblioteca/histórico vazios.
     */
    public Utilizador() {
        this.nome = "";
        this.email = "";
        this.morada = "";
        this.plano = null;
        this.biblioteca = new Biblioteca();
        this.historico = new ArrayList<>();
    }

    /**
     * Construtor com parâmetros para inicializar o utilizador com os dados fornecidos.
     * 
     * @param nome Nome do utilizador
     * @param email Email do utilizador
     * @param morada Morada do utilizador
     * @param plano Plano de subscrição associado ao utilizador
     */
    public Utilizador(String nome, String email, String morada, PlanoSubscricao plano) {
        this.nome = nome;
        this.email = email;
        this.morada = morada;
        this.plano = plano;
        this.biblioteca = new Biblioteca();
        this.historico = new ArrayList<>();
    }

    /**
     * Construtor de cópia para criar um novo utilizador com base num outro.
     * 
     * @param umUtilizador Instância de Utilizador para copiar
     */
    public Utilizador(Utilizador umUtilizador) {
        this.nome = umUtilizador.getNome();
        this.email = umUtilizador.getEmail();
        this.morada = umUtilizador.getMorada();
        this.plano = umUtilizador.getPlano();
        this.biblioteca = umUtilizador.getBiblioteca().clone();
        this.historico = new ArrayList<>();
        for (Historico h : umUtilizador.getHistorico()) {
            this.historico.add(h.clone());
        }
    }

    /**
     * Obtém o nome do utilizador.
     * 
     * @return Nome do utilizador
     */
    public String getNome() {
        return nome;
    }

    /**
     * Obtém o email do utilizador.
     * 
     * @return Email do utilizador
     */
    public String getEmail() {
        return email;
    }

    /**
     * Obtém a morada do utilizador.
     * 
     * @return Morada do utilizador
     */
    public String getMorada() {
        return morada;
    }

    /**
     * Obtém o plano de subscrição do utilizador.
     * 
     * @return Plano de subscrição
     */
    public PlanoSubscricao getPlano() {
        return plano;
    }

    /**
     * Obtém uma cópia da biblioteca do utilizador.
     * 
     * @return Cópia da Biblioteca
     */
    public Biblioteca getBiblioteca() {
        return biblioteca.clone();
    }

    /**
     * Obtém as playlists privadas do utilizador.
     * 
     * @return Lista de playlists privadas
     */
    public List<Playlist> getPlaylistsPrivadas() {
        return biblioteca.getPlaylists();
    }

    /**
     * Obtém os álbuns privados do utilizador.
     * 
     * @return Lista de álbuns privados
     */
    public List<Album> getAlbunsPrivados() {
        return biblioteca.getAlbuns();
    }

    /**
     * Obtém uma cópia do histórico de músicas reproduzidas pelo utilizador.
     * 
     * @return Lista com cópias do histórico
     */
    public List<Historico> getHistorico() {
        List<Historico> res = new ArrayList<>();
        for (Historico h : this.historico) {
            res.add(h.clone());
        }
        return res;
    }

    /**
     * Obtém a playlist de favoritos do utilizador.
     * 
     * @return PlaylistFavoritos com as músicas favoritas
     */
    public PlaylistFavoritos getFavoritos() {
        return biblioteca.getFavoritos();
    }

    /**
     * Define o nome do utilizador.
     * 
     * @param nome Novo nome do utilizador
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Define o email do utilizador.
     * 
     * @param email Novo email do utilizador
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Define a morada do utilizador.
     * 
     * @param morada Nova morada do utilizador
     */
    public void setMorada(String morada) {
        this.morada = morada;
    }

    /**
     * Define o plano de subscrição do utilizador.
     * 
     * @param plano Novo plano de subscrição
     */
    public void setPlano(PlanoSubscricao plano) {
        this.plano = plano;
    }

    /**
     * Define a biblioteca do utilizador, criando uma cópia da biblioteca passada.
     * 
     * @param biblioteca Nova biblioteca a definir
     */
    public void setBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca.clone();
    }

    /**
     * Define o histórico de reproduções do utilizador, criando cópias de cada entrada.
     * 
     * @param historico Nova lista de histórico
     */
    public void setHistorico(List<Historico> historico) {
        this.historico = new ArrayList<>();
        for (Historico h : historico) {
            this.historico.add(h.clone());
        }
    }

    /**
     * Define a playlist de favoritos do utilizador, criando uma cópia.
     * Se o parâmetro for null, define uma playlist de favoritos vazia.
     * 
     * @param favoritos PlaylistFavoritos a definir
     */
    public void setFavoritos(PlaylistFavoritos favoritos) {
        if (favoritos != null) {
            this.biblioteca.setFavoritos(favoritos.clone());
        } else {
            this.biblioteca.setFavoritos(new PlaylistFavoritos());
        }
    }

    /**
     * Cria e devolve uma cópia deste utilizador.
     * 
     * @return Cópia do utilizador
     */
    public Utilizador clone() {
        return new Utilizador(this);
    }

    /**
     * Verifica se este utilizador é igual a outro objeto.
     * Dois utilizadores são iguais se todos os seus atributos principais forem iguais.
     * 
     * @param o Objeto a comparar
     * @return true se forem iguais, false caso contrário
     */
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Utilizador u = (Utilizador) o;
        return this.nome.equals(u.getNome()) &&
               this.email.equals(u.getEmail()) &&
               this.morada.equals(u.getMorada()) &&
               this.plano.equals(u.getPlano()) &&
               this.biblioteca.equals(u.getBiblioteca()) &&
               this.getHistorico().equals(u.getHistorico());
    }

    /**
     * Gera um código hash para o utilizador, consistente com o método equals.
     *
     * @return Código hash inteiro representando este utilizador.
     */
    @Override
    public int hashCode() {
        return Objects.hash(nome, email, morada, plano, biblioteca, historico);
    }

    /**
     * Representação textual do utilizador.
     * Mostra nome, email, morada e o nome do tipo do plano.
     * 
     * @return String formatada com os dados do utilizador
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(this.nome).append("\n");
        sb.append("Email: ").append(this.email).append("\n");
        sb.append("Morada: ").append(this.morada).append("\n");
        sb.append("Plano: ").append(this.plano.getClass().getSimpleName()).append("\n");
        return sb.toString();
    }

    /**
     * Adiciona uma entrada ao histórico de reproduções com a data atual.
     * 
     * @param nomeMusica Nome da música que foi reproduzida
     */
    public void adicionarAoHistorico(String nomeMusica) {
        Historico h = new Historico(nomeMusica, LocalDate.now());
        this.historico.add(h);
    }

    /**
     * Verifica se o utilizador tem o plano Free.
     * 
     * @return true se o plano for Free, false caso contrário
     */
    public boolean isFree() {
        return this.plano.getClass().getSimpleName().equals("Free");
    }

    /**
     * Verifica se o utilizador pode criar playlists (planos que não sejam Free).
     * 
     * @return true se o utilizador pode criar playlists, false caso contrário
     */
    public boolean podeCriarPlaylist() {
        return !isFree();
    }

    /**
     * Adiciona uma playlist à biblioteca do utilizador.
     * 
     * @param p Playlist a adicionar
     * @throws PlaylistErroException Se ocorrer erro ao adicionar a playlist
     * @throws PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException Se o plano do utilizador não permitir adicionar playlists
     */
    public void adicionarPlaylist(Playlist p) throws PlaylistErroException, PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException {
        if (!podeCriarPlaylist()) {
            throw new PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException("Utilizadores com plano Free não podem criar playlists.");
        }
        this.biblioteca.adicionarPlaylist(p);
    }

    /**
     * Adiciona um álbum à biblioteca do utilizador.
     * 
     * @param a Álbum a adicionar
     * @throws AlbumExisteException Se o álbum já existir na biblioteca
     */
    public void adicionarAlbum(Album a) throws AlbumExisteException {
        this.biblioteca.adicionarAlbum(a);
    }
}
