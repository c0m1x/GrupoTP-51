import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Utilizador implements Serializable{
    private String nome;
    private String email;
    private String morada;
    private PlanoSubscricao plano;
    private List<Playlist> playlistsPrivadas;

    public Utilizador() {
        this.nome = "";
        this.email = "";
        this.morada = "";
        this.plano = null;
        this.playlistsPrivadas = new ArrayList<>();
    }

    public Utilizador(String nome, String email, String morada, PlanoSubscricao plano ) {
        this.nome = nome;
        this.email = email;
        this.morada = morada;
        this.plano = plano;
        this.playlistsPrivadas = new ArrayList<>();
    }

    public Utilizador (Utilizador umUtilizador){
        this.nome = umUtilizador.getNome();
        this.email = umUtilizador.getEmail();
        this.morada = umUtilizador.getMorada();
        this.plano = umUtilizador.getPlano();
        this.playlistsPrivadas = umUtilizador.getPlaylistsPrivadas();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getMorada() {
        return morada;
    }

    public PlanoSubscricao getPlano(){
        return plano;
    }

    public List<Playlist> getPlaylistsPrivadas() {
        return new ArrayList<>(this.playlistsPrivadas);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMorada(String morada) {
        this.morada = morada;
    }

    public void setPlano(PlanoSubscricao plano){
        this.plano = plano;
    }

    public void setPlaylistsPrivadas(List<Playlist> playlistsPrivadas) {
        this.playlistsPrivadas = new ArrayList<>(playlistsPrivadas);
    }

    public Utilizador clone(){
        return new Utilizador(this);
    }

    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        Utilizador u = (Utilizador) o;
        return this.nome.equals(u.getNome()) &&
               this.email.equals(u.getEmail()) &&
               this.morada.equals(u.getMorada()) &&
               this.plano.equals(u.getPlano()) &&
               this.getPlaylistsPrivadas().equals(u.getPlaylistsPrivadas());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(this.nome).append("\n");
        sb.append("Email: ").append(this.email).append("\n");
        sb.append("Morada: ").append(this.morada).append("\n");
        sb.append("Plano: ").append(this.plano.getClass().getSimpleName()).append("\n");
        return sb.toString();
    }


  
    public boolean isFree() {
        return this.plano.getClass().getSimpleName().equals("Free");
    }
    
    public boolean podeCriarPlaylist() {
        return !isFree();
    }

    public void adicionarPlaylistPrivada(Playlist p) {
        if (p == null || !podeCriarPlaylist()) {
            System.out.println("❌ Playlist inválida ou Utilizador com plano Free não pode criar playlists privadas.");
            return;
        }

        for (Playlist playlist : playlistsPrivadas) {
            if (playlist.getNome().equalsIgnoreCase(p.getNome())) {
                System.out.println("❌ Já existe uma playlist com o nome '" + p.getNome() + "'.");
                return;
            }
        }

        this.playlistsPrivadas.add(p.clone());
        System.out.println("✅ Playlist '" + p.getNome() + "' adicionada com sucesso.");
    }

    public boolean criarPlaylist(String nome) {
        if (!podeCriarPlaylist()) {
            System.out.println("❌ Não tem permissão para criar playlists privadas.");
            return false;
        }
        
 
        for (Playlist playlist : playlistsPrivadas) {
            if (playlist.getNome().equalsIgnoreCase(nome)) {
                System.out.println("❌ Já existe uma playlist com o nome '" + nome + "'.");
                return false;
            }
        }
            
        Playlist novaPlaylist = new Playlist(nome);
        playlistsPrivadas.add(novaPlaylist);
        System.out.println("✅ Playlist '" + nome + "' criada com sucesso.");
        return true;
    }

    public boolean adicionarMusicaAPlaylist(String nomePlaylist, Musica musica) {
        if (musica == null) {
            System.out.println("❌ Música inválida.");
            return false;
        }

        for (Playlist playlist : playlistsPrivadas) {
            if (playlist.getNome().equalsIgnoreCase(nomePlaylist)) {
                playlist.adicionarMusica(musica);  
                System.out.println("✅ Música '" + musica.getNome() + "' adicionada à playlist '" + nomePlaylist + "' com sucesso.");
                return true;
            }
        }
        System.out.println("❌ Playlist não encontrada.");
        return false;
    }
}