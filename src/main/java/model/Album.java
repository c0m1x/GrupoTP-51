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


    public Album() {
        this.nome = "";
        this.artista = "";
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    public Album(String nome, String artista, List<Musica> musicas) {
        this.nome = nome;
        this.artista = artista;
        this.musicas = musicas;
        this.indiceAtual = 0;
        this.modoAleatorio = false;
    }

    public Album (Album umAlbum){
        this.nome = umAlbum.getNome();
        this.artista=umAlbum.getArtista();
        this.musicas = umAlbum.getMusicas();
        this.indiceAtual = umAlbum.indiceAtual;
        this.modoAleatorio = umAlbum.modoAleatorio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }


    public List<Musica> getMusicas() {
        List<Musica> res = new ArrayList<>();
        for(Musica m : this.musicas) {
            res.add(m);
        }
        return res;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = new ArrayList<>();
        for(Musica m : musicas) this.musicas.add(m);
        this.indiceAtual = 0;
    }
 

    public Album clone(){
        return new Album(this);
    }


    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Album a = (Album) o;
        return this.nome.equals(a.getNome()) && this.artista.equals(a.getArtista()) &&
               this.musicas.equals(a.getMusicas());
    }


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

    public void reproduzirNormal(Utilizador utilizador) {
        this.indiceAtual = 0;
        this.modoAleatorio = false;

        for (Musica musica : musicas) {
            musica.registarReproducao();
            utilizador.getPlano().registarReproducao();
            utilizador.adicionarAoHistorico(musica.getNome());
        }
    }

    public void reproduzirAleatorio(Utilizador utilizador) {
        this.modoAleatorio = true;
        this.indiceAtual = new Random().nextInt(musicas.size());
    
        Musica musica = musicas.get(indiceAtual);
        musica.registarReproducao();
        utilizador.getPlano().registarReproducao();
        utilizador.adicionarAoHistorico(musica.getNome());
    }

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
    
    
        public void retroceder(Utilizador utilizador) {
            if (!utilizador.isFree()) {
                if (!modoAleatorio && indiceAtual > 0) {
                    indiceAtual--;
                }
            } else {
                System.out.println("⚠️ Não tem permissão para retroceder nesta playlist.");
            }
        }
    
    public Musica getMusicaAtual() {
        if (musicas.isEmpty()) return null;
        return musicas.get(indiceAtual);
    }
}


