package model;

import java.io.Serializable;
import java.util.*;

/**
 * Representa uma playlist de músicas que pode ser reproduzida
 * em modo normal ou aleatório.
 * Implementa a interface Playable para suportar operações de reprodução.
 */
public class Playlist implements Playable, Serializable {

    private static final long serialVersionUID = 5944004978648334269L;

    private String nome;
    private List<Musica> musicas;
    private int indiceAtual;
    private boolean modoAleatorio;

    /**
     * Construtor vazio que inicializa uma playlist vazia.
     */
    public Playlist() {
        this.nome = "";
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    /**
     * Construtor que inicializa a playlist com um nome.
     * @param nome Nome da playlist.
     */
    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }
    
    /**
     * Construtor que inicializa a playlist com um nome e uma lista de músicas.
     * @param nome Nome da playlist.
     * @param musicas Lista de músicas da playlist.
     */
    public Playlist(String nome, List<Musica> musicas) {
        this.nome = nome;
        this.musicas = musicas;
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    /**
     * Construtor de cópia.
     * @param umPlaylist Playlist a copiar.
     */
    public Playlist(Playlist umPlaylist) {
        this.nome = umPlaylist.getNome();
        this.musicas = umPlaylist.getMusicas();
        this.indiceAtual = umPlaylist.indiceAtual;
        this.modoAleatorio = umPlaylist.modoAleatorio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Obtém uma cópia da lista de músicas da playlist.
     * @return Lista de músicas clonadas.
     */
    public List<Musica> getMusicas() {
        List<Musica> res = new ArrayList<>();
        for(Musica m : this.musicas) {
            res.add(m.clone());
        }
        return res;
    }

    /**
     * Define a lista de músicas da playlist.
     * @param musicas Lista de músicas a definir.
     */
    public void setMusicas(List<Musica> musicas) {
        this.musicas = new ArrayList<>(musicas);
        this.indiceAtual = 0;
    }

    /**
     * Adiciona uma música à playlist.
     * @param musica Música a adicionar.
     */
    public void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    /**
     * Remove uma música da playlist.
     * @param musica Música a remover.
     */
    public void removerMusica(Musica musica) {
        this.musicas.removeIf(m -> m.equals(musica));
    }
    
    /**
     * Cria um clone desta playlist.
     * @return Nova instância clone da playlist.
     */
    public Playlist clone() {
        return new Playlist(this);
    }

    /**
     * Compara esta playlist com outro objeto para verificar igualdade.
     *
     * @param o Objeto a comparar com esta playlist.
     * @return true se o objeto for uma Playlist com o mesmo nome e músicas; false caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Playlist p = (Playlist) o;
        return this.nome.equals(p.getNome()) && this.musicas.equals(p.musicas);
    }

    /**
     * Gera um código hash para a playlist, consistente com o método equals.
     *
     * @return Código hash inteiro representando esta playlist.
     */
    @Override
    public int hashCode() {
        return Objects.hash(nome, musicas);
    }

    /**
     * Retorna uma representação textual da playlist.
     *
     * @return String representando a playlist.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome da Playlist: ").append(this.nome).append("\n");
        sb.append(this.musicas.toString());
        return sb.toString();
    }


    // Métodos da interface Playable

    /**
     * Reproduz a playlist em modo normal.
     * Para cada música, incrementa o contador de reproduções e atualiza o plano do utilizador.
     * @param utilizador Utilizador que ouve a playlist.
     */
    public void reproduzirNormal(Utilizador utilizador) {
        this.indiceAtual = 0;
        this.modoAleatorio = false;

        for (Musica musica : musicas) {
            musica.registarReproducao();
            utilizador.getPlano().registarReproducao();
        }
    }

    /**
     * Reproduz a playlist em modo aleatório.
     * Seleciona uma música aleatória para reprodução.
     * @param utilizador Utilizador que ouve a playlist.
     */
    public void reproduzirAleatorio(Utilizador utilizador) {
        if (getMusicas().isEmpty()) {
            return;
        }
        
        this.modoAleatorio = true;
        this.indiceAtual = new Random().nextInt(musicas.size());
    
        Musica musica = musicas.get(indiceAtual);
        musica.registarReproducao();
        utilizador.getPlano().registarReproducao();
    }

    /**
     * Avança para a próxima música na playlist,
     * dependendo do modo (normal ou aleatório) e do plano do utilizador.
     * @param utilizador Utilizador que controla a reprodução.
     */
    public void avancar(Utilizador utilizador) {
        if (!utilizador.isFree()) {
            if (!modoAleatorio && indiceAtual < musicas.size() - 1) {
                indiceAtual++;
            } else if (modoAleatorio) {
                Random rand = new Random();
                int novoIndice;
    
                do {
                    novoIndice = rand.nextInt(musicas.size());
                } while (novoIndice == indiceAtual && musicas.size() > 1);
            
                indiceAtual = novoIndice;
            }
        }
    }

    /**
     * Retrocede para a música anterior na playlist,
     * se o utilizador não for Free e possuir a playlist.
     * @param utilizador Utilizador que controla a reprodução.
     */
    public void retroceder(Utilizador utilizador) {
        if (!utilizador.isFree() && utilizadorPossuiPlaylist(utilizador)) {
            if (!modoAleatorio && indiceAtual > 0) {
                indiceAtual--;
            }
        }
    }

    /**
     * Verifica se o utilizador possui esta playlist.
     * @param utilizador Utilizador a verificar.
     * @return true se o utilizador possui a playlist, false caso contrário.
     */
    private boolean utilizadorPossuiPlaylist(Utilizador utilizador) {
        for (Playlist p : utilizador.getPlaylistsPrivadas()) {
            if (p.getNome().equals(this.nome)) return true;
        }
        return false;
    }

    /**
     * Obtém a música atualmente selecionada na playlist.
     * @return Música atual ou null se a lista estiver vazia.
     */
    public Musica getMusicaAtual() {
        if (musicas.isEmpty()) return null;
        return musicas.get(indiceAtual);
    }
}
