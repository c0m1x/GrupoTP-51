package model;

import java.io.Serializable;
import java.util.*;

public class Album implements Playable, Serializable {
    private static final long serialVersionUID = 1L;

    private String nome;
    private String artista;
    private List<Musica> musicas;
    private int indiceAtual;
    private boolean modoAleatorio;

    /**
     * Construtor padrão que inicializa um álbum vazio.
     */
    public Album() {
        this.nome = "";
        this.artista = "";
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    /**
     * Construtor que inicializa o álbum com nome, artista e lista de músicas.
     *
     * @param nome Nome do álbum.
     * @param artista Nome do artista.
     * @param musicas Lista de músicas do álbum.
     */
    public Album(String nome, String artista, List<Musica> musicas) {
        this.nome = nome;
        this.artista = artista;
        this.musicas = musicas;
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    /**
     * Construtor de cópia que cria uma nova instância baseada em outro álbum.
     *
     * @param umAlbum Álbum a ser copiado.
     */
    public Album (Album umAlbum){
        this.nome = umAlbum.getNome();
        this.artista=umAlbum.getArtista();
        this.musicas = umAlbum.getMusicas();
        this.indiceAtual = umAlbum.indiceAtual;
        this.modoAleatorio = umAlbum.modoAleatorio;
    }

    /**
     * Retorna o nome do álbum.
     *
     * @return Nome do álbum.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o nome do álbum.
     *
     * @param nome Novo nome do álbum.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna o nome do artista do álbum.
     *
     * @return Nome do artista.
     */
    public String getArtista() {
        return artista;
    }

    /**
     * Define o nome do artista do álbum.
     *
     * @param artista Novo nome do artista.
     */
    public void setArtista(String artista) {
        this.artista = artista;
    }

    /**
     * Retorna uma cópia da lista de músicas do álbum.
     *
     * @return Lista das músicas.
     */
    public List<Musica> getMusicas() {
        List<Musica> res = new ArrayList<>();
        for(Musica m : this.musicas) {
            res.add(m);
        }
        return res;
    }

    /**
     * Define a lista de músicas do álbum e reinicia o índice atual.
     *
     * @param musicas Nova lista de músicas.
     */
    public void setMusicas(List<Musica> musicas) {
        this.musicas = new ArrayList<>();
        for(Musica m : musicas) this.musicas.add(m);
        this.indiceAtual = 0;
    }

    /**
     * Cria e retorna uma cópia do álbum atual.
     *
     * @return Uma nova instância (clone) do álbum.
     */
    public Album clone(){
        return new Album(this);
    }

    /**
     * Compara o álbum atual com outro objeto para verificar igualdade.
     *
     * @param o Objeto a comparar.
     * @return true se forem iguais; caso contrário, false.
     */
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Album a = (Album) o;
        return this.nome.equals(a.getNome()) && this.artista.equals(a.getArtista()) &&
               this.musicas.equals(a.getMusicas());
    }

    /**
     * Gera um código hash para o álbum, consistente com o método equals.
     *
     * @return Código hash inteiro representando este álbum.
     */
    @Override
    public int hashCode() {
        return Objects.hash(nome, artista, musicas);
    }

    /**
     * Retorna a representação em string do álbum, incluindo suas músicas.
     *
     * @return String descritiva do álbum.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("- ").append(this.nome).append(" | ").append(this.artista).append(" | [\n");
    
        for (Musica m : this.musicas) {
            sb.append(m.toString()).append("\n");
        }
    
        sb.append("]");
        return sb.toString();
    }

    // Métodos do Playable

    /**
     * Reproduz o álbum sequencialmente do início ao fim para um utilizador,
     * registando reproduções e adicionando músicas ao histórico do utilizador.
     *
     * @param utilizador Utilizador que está a ouvir o álbum.
     */
    public void reproduzirNormal(Utilizador utilizador) {
        this.indiceAtual = 0;
        this.modoAleatorio = false;

        for (Musica musica : musicas) {
            musica.registarReproducao();
            utilizador.getPlano().registarReproducao();
            utilizador.adicionarAoHistorico(musica.getNome());
        }
    }

    /**
     * Reproduz uma música aleatória do álbum para um utilizador,
     * registando a reprodução e adicionando a música ao histórico do utilizador.
     *
     * @param utilizador Utilizador que está a ouvir o álbum.
     */
    public void reproduzirAleatorio(Utilizador utilizador) {
        this.modoAleatorio = true;
        this.indiceAtual = new Random().nextInt(musicas.size());
    
        Musica musica = musicas.get(indiceAtual);
        musica.registarReproducao();
        utilizador.getPlano().registarReproducao();
        utilizador.adicionarAoHistorico(musica.getNome());
    }

    /**
     * Avança para a próxima música no álbum, considerando o modo aleatório,
     * apenas se o utilizador não for do plano gratuito.
     *
     * @param utilizador Utilizador que está a ouvir o álbum.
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
     * Retrocede para a música anterior no álbum, se não estiver em modo aleatório,
     * apenas se o utilizador não for do plano gratuito.
     *
     * @param utilizador Utilizador que está a ouvir o álbum.
     */
    public void retroceder(Utilizador utilizador) {
        if (!utilizador.isFree()) {
            if (!modoAleatorio && indiceAtual > 0) {
                indiceAtual--;
            }
        }
    }

    /**
     * Obtém a música atualmente selecionada no álbum.
     *
     * @return Música atual, ou null se a lista de músicas estiver vazia.
     */
    public Musica getMusicaAtual() {
        if (musicas.isEmpty()) return null;
        return musicas.get(indiceAtual);
    }
}
