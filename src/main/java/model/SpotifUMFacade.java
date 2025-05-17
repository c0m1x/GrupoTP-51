package model;
import Data.DadosData;
import exceptions.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;
import observer.*;

public class SpotifUMFacade extends ObservableM implements Serializable {
    private Playable conteudoEmReproducao;
    private Utilizador UtilizadorAtual;
    private Map<String, Utilizador> utilizadores;
    private Map<String, Album> albuns;
    private Map<String, Playlist> playlists;

    private static final String FICHEIRO_UTILIZADORES = "utilizadores.bin";
    private static final String FICHEIRO_ALBUNS = "albuns.bin";
    private static final String FICHEIRO_PLAYLISTS = "playlists.bin";

    public SpotifUMFacade() {
        try {
            this.utilizadores = DadosData.carregarDeFicheiroBinario(FICHEIRO_UTILIZADORES);
            this.notificarObservers("MAIN:Utilizadores carregados com sucesso");
            System.out.println("User carregados");
        } catch (ErroCarregarFicheiroException e) {
            this.utilizadores = new HashMap<>();
        }
    
        try {
            this.albuns = DadosData.carregarDeFicheiroBinario(FICHEIRO_ALBUNS);
            this.notificarObservers("MAIN:Albuns carregados com sucesso");
            System.out.println("Albuns carregados");
        } catch (ErroCarregarFicheiroException e) {
            this.albuns = new HashMap<>();
        }
    
        try {
            this.playlists = DadosData.carregarDeFicheiroBinario(FICHEIRO_PLAYLISTS);
            this.notificarObservers("MAIN:Playlists carregadas com sucesso");
            System.out.println("Playlists carregados");
        } catch (ErroCarregarFicheiroException e) {
            this.playlists = new HashMap<>();
        }
    
        this.UtilizadorAtual = null;
    }

    // Sessão
    public void login(String email) throws UtilizadorNaoExisteException {
        Utilizador u = utilizadores.get(email);
        if (u != null) {
            this.UtilizadorAtual = u;
            this.notificarObservers("MAIN:Login efetuado com sucesso");
        } else {
            throw new UtilizadorNaoExisteException("Utilizador não encontrado.");
        }
    }


    public void logout() {
        this.UtilizadorAtual = null;
    }

    public boolean isSessaoAtiva() {
        return this.UtilizadorAtual != null;
    }

    public String getEmailUtilizadorAtual() {
        if (UtilizadorAtual == null) return null;
        return UtilizadorAtual.getEmail();
    }

    public PlanoSubscricao getPlanoUtilizadorAtual() {
        if (UtilizadorAtual == null) return null;
        return UtilizadorAtual.getPlano();
    }

    // Utilizadores
    public void guardarUtilizadores() throws ErroGuardarFicheiroException {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_UTILIZADORES, this.utilizadores);
    }
    

    public Map<String, Utilizador> getUtilizadorMap() {
        Map<String, Utilizador> res = new HashMap<>();
        for (Map.Entry<String, Utilizador> entry : this.utilizadores.entrySet()) {
            res.put(entry.getKey(), entry.getValue().clone());
        }
        return res;
    }

    public boolean existeUtilizador(String email) {
        return utilizadores.containsKey(email);
    }

    public void criarUtilizador(String nome, String email, String morada, PlanoSubscricao plano) throws UtilizadorExisteException, ErroGuardarFicheiroException{
        if (existeUtilizador(email)) {
            throw new UtilizadorExisteException("Já existe um utilizador com esse email.");
        }
        Utilizador u = new Utilizador(nome, email, morada, plano);
        utilizadores.put(email, u.clone());
        guardarUtilizadores();
        this.notificarObservers("MAIN:Utilizador criado com sucesso");
    }
    

    public void listarUtilizadores() {
        if (utilizadores.isEmpty()) {
            notificarObservers("Nenhum Utilizador Registado");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ADMIN:\n Lista de utilizadores registados:\n");
        for (Utilizador u : utilizadores.values()) {
            sb.append("- ").append(u.getNome())
          .append(" | ").append(u.getEmail())
          .append(" | ").append(u.getPlano())
          .append("\n");
        }   

        notificarObservers(sb.toString());
    }

    public boolean podeUtilizadorCriarPlaylist() throws UtilizadorNaoPodeCriarPlaylistException{
        if(UtilizadorAtual != null && UtilizadorAtual.podeCriarPlaylist()){
            return true;
        }else{
            throw new UtilizadorNaoPodeCriarPlaylistException("O plano deste Utilizador não permite criar playlists");
        }
    }

    public Utilizador getUtilizadorAtual() {
        if (this.UtilizadorAtual == null) return null;
        return this.UtilizadorAtual.clone(); 
    }
    
    public int getPontosUtilizadorAtual() {
        if (UtilizadorAtual == null) throw new IllegalStateException("Nenhum utilizador com sessão iniciada.");
        return UtilizadorAtual.getPlano().getPontos();
    }
    
    

    // Álbuns
    public void guardarAlbuns() throws ErroGuardarFicheiroException{
        DadosData.guardarEmFicheiroBinario(FICHEIRO_ALBUNS, this.albuns);
    }

    public void criarAlbum(String nome, String artista, List<List<String>> dadosMusicas)
            throws AlbumExisteException, ErroGuardarFicheiroException {
    
        if (albuns.containsKey(nome)) {
            throw new AlbumExisteException("Já existe um álbum com esse nome.");
        }

        List<Musica> musicas = new ArrayList<>();
        for (List<String> dados : dadosMusicas) {
            musicas.add(criarMusicaAPartirDeDados(dados));
        }

        Album album = new Album(nome, artista, musicas);
        albuns.put(nome, album.clone());
        guardarAlbuns();
        this.notificarObservers("ADMIN: Álbum criado com sucesso");
    }

    private Musica criarMusicaAPartirDeDados(List<String> dados) {
        String nome = dados.get(0);
        String artista = dados.get(1);
        String nomeEditora = dados.get(2);
        String letra = dados.get(3);
        String notas = dados.get(4);
        String genero = dados.get(5);
        double duracao = Double.parseDouble(dados.get(6));
        boolean isMultimedia = Boolean.parseBoolean(dados.get(7));
        boolean isExplicita = Boolean.parseBoolean(dados.get(8));
        String videoUrl = dados.size() > 9 ? dados.get(9) : "";

        if (isMultimedia) {
            return new MusicaMultimedia(nome, artista, nomeEditora, letra, notas, genero, duracao, videoUrl);
        }

        Musica musicaBase = new Musica(nome, artista, nomeEditora, letra, notas, genero, duracao);

        if (isExplicita) {
            return new Musica(nome, artista, nomeEditora, letra, notas, genero, duracao) {
                @Override
                public String toString() {
                    return super.toString() + "AVISO: Esta música contém conteúdo explícito\n";
                }
            };
        }

        return musicaBase;
    }
    
    

    public void listarAlbuns() {
        if (albuns.isEmpty()) {
            notificarObservers("Nenhum álbum criado.");
            return;
        }
    
        StringBuilder sb = new StringBuilder();
        sb.append("ADMIN:\nLista de álbuns registados:\n");
    
        for (Album a : albuns.values()) {
            sb.append("- Álbum: ").append(a.getNome())
              .append(" | Artista: ").append(a.getArtista())
              .append(" | ").append(a.getMusicas().size()).append(" música(s)\n");
    
            // Listar músicas do álbum com número de reproduções
            for (Musica m : a.getMusicas()) {
                sb.append("    • ").append(m.getNome())
                  .append(" |Artista: ").append(m.getArtista())
                  .append(" | Duração: ").append(m.getDuracao()).append("s")
                  .append(" | Género: ").append(m.getGenero())
                  .append(" | Reproduções: ").append(m.getContador()).append("\n");
            }
        }
    
        notificarObservers(sb.toString());
    }
    

    

    public Album procurarAlbum(String nome) {
        return albuns.get(nome);
    }

    public void removerAlbum(String nome) {
        albuns.remove(nome);
    }

    public Musica procurarMusica(String nomeAlbum, String nomeMusica) throws AlbumNaoExisteException, MusicaNaoExisteException {
        Album album = albuns.get(nomeAlbum);
        if (album == null) {
            throw new AlbumNaoExisteException("Álbum não encontrado: ");
        }

        for (Musica m : album.getMusicas()) {
            if (m.getNome().equalsIgnoreCase(nomeMusica)) {
                return m.clone(); // devolvemos clone para manter encapsulamento
            }
        }

        throw new MusicaNaoExisteException("Música não encontrada");
    }

    public void adicionarAlbumABiblioteca(String nomeAlbum)throws AlbumNaoExisteException,
    PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException,ErroGuardarFicheiroException{
        
        Album a = albuns.get(nomeAlbum);
        
        if (a == null) throw new AlbumNaoExisteException ("Playlist não encontrada.");
        
        if (!(UtilizadorAtual.getPlano() instanceof PremiumBase || UtilizadorAtual.getPlano() instanceof PremiumTop))
            throw new PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException
            ("Apenas utilizadores premium podem adicionar playlists do sistema.");
        
        UtilizadorAtual.adicionarAlbum(a);
        guardarUtilizadores();
        this.notificarObservers("USER:Playlist adicionada com sucesso ao User");
    }

    // Playlists
    public void guardarPlaylists() throws ErroGuardarFicheiroException{
            DadosData.guardarEmFicheiroBinario(FICHEIRO_PLAYLISTS, playlists);
        }

    public void criarPlaylist(String nome, List<String> dadosMusicas, boolean publica)
            throws PlanoSoPermiteCriarPlaylistsPrivadasException,
                   AlbumNaoExisteException, MusicaNaoExisteException , ErroGuardarFicheiroException{

        List<Musica> musicas = new ArrayList<>();

        for (int i = 0; i < dadosMusicas.size(); i += 2) {
            String nomeMusica = dadosMusicas.get(i);
            String nomeAlbum = dadosMusicas.get(i + 1);
            Musica m = procurarMusica(nomeMusica, nomeAlbum); 
            musicas.add(m);
        }

        Playlist playlist = new Playlist(nome, musicas);

        boolean podeSerPublica = UtilizadorAtual.getPlano() instanceof PremiumBase ||
                                 UtilizadorAtual.getPlano() instanceof PremiumTop;

        if (publica) {
            if (podeSerPublica) {
                playlists.put(nome, playlist);
            } else {
                throw new PlanoSoPermiteCriarPlaylistsPrivadasException(
                    "A playlist será criada como privada, pois o plano não permite públicas.");
            }
        }

        UtilizadorAtual.adicionarPlaylist(playlist);
        guardarPlaylists();
        guardarUtilizadores();
        this.notificarObservers("USER:Playlist criada com sucesso");
    }

    

    public void criarPlaylistPublicaAdmin(String nome, List<List<String>> musicasRef)
        throws PlaylistErroException, AlbumNaoExisteException, MusicaNaoExisteException,ErroGuardarFicheiroException {

        List<Musica> musicas = new ArrayList<>();

        for (List<String> ref : musicasRef) {
            if (ref.size() < 2) continue; // Proteção extra

            String nomeAlbum = ref.get(0);
            String tituloMusica = ref.get(1);
            Musica m = procurarMusica(nomeAlbum, tituloMusica);
            musicas.add(m);
        }

        Playlist playlist = new Playlist(nome, musicas);

        if (playlist.getNome() == null || playlist.getNome().isEmpty()) {
            throw new PlaylistErroException("Erro ao criar playlist");
        }

        playlists.put(nome, playlist);
        guardarPlaylists();
        this.notificarObservers("ADMIN: Playlist criada com sucesso");
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) {
            notificarObservers("NENHUMA_PLAYLIST");
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("ADMIN:\nLista de playlists:\n");
        for (Playlist p : playlists.values()) {
            sb.append("- ").append(p.getNome()).append("\n");
        }
        
        String mensagem = sb.toString();
        notificarObservers(mensagem);
    }
    

    public void listarPlaylistsPrivadas() {
        if (UtilizadorAtual == null) {
            System.out.println("❌ Utilizador não encontrado.");
            return;
        }
    
        List<Playlist> priv = UtilizadorAtual.getPlaylistsPrivadas();
        List<Album> albuns = UtilizadorAtual.getAlbunsPrivados(); // Supõe-se que este método exista
    
        boolean temPlaylists = !priv.isEmpty();
        boolean temAlbuns = !albuns.isEmpty();
    
        System.out.println("\n🎵 Biblioteca pessoal de " + UtilizadorAtual.getNome() + ":");
    
        // Listar playlists privadas
        if (temPlaylists) {
            System.out.println("\n📋 Playlists privadas:");
            for (Playlist p : priv) {
                System.out.println("- " + p.getNome() + " (" + p.getMusicas().size() + " músicas)");
            }
        }
    
        // Adicionar favoritos, se existirem
        PlaylistFavoritos fav = UtilizadorAtual.getFavoritos();
        if (fav != null && !fav.getMusicas().isEmpty()) {
            System.out.println("- Favoritos (" + fav.getMusicas().size() + " músicas)");
        }
    
        if (!temPlaylists && (fav == null || fav.getMusicas().isEmpty())) {
            System.out.println("ℹ️ O utilizador não tem playlists privadas.");
        }
    
        // Listar álbuns pessoais
        if (temAlbuns) {
            System.out.println("\n💿 Álbuns pessoais:");
            for (Album a : albuns) {
                System.out.println("- " + a.getNome() + " (" + a.getMusicas().size() + " músicas)");
            }
        }
    
        if (!temAlbuns) {
            System.out.println("\nℹ️ O utilizador não tem álbuns pessoais.");
        }
    }
    
    

    public void adicionarPlaylistDoSistemaAoUtilizador(String nomePlaylist) throws PlaylistNaoExisteException,
    PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException,ErroGuardarFicheiroException{
        
        Playlist p = playlists.get(nomePlaylist);
        
        if (p == null) throw new PlaylistNaoExisteException ("Playlist não encontrada.");
        
        if (!(UtilizadorAtual.getPlano() instanceof PremiumBase || UtilizadorAtual.getPlano() instanceof PremiumTop))
            throw new PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException
            ("Apenas utilizadores premium podem adicionar playlists do sistema.");
        
        UtilizadorAtual.adicionarPlaylist(p);
        guardarUtilizadores();
        this.notificarObservers("USER:Playlist adicionada com sucesso ao User");
    }

    public Playlist procurarPlaylist(String nome) {
        if (playlists.containsKey(nome)) {
            return playlists.get(nome);
        }
    
        if (UtilizadorAtual != null) {
            if ("Favoritos".equalsIgnoreCase(nome)) {
                return UtilizadorAtual.getFavoritos(); // Adiciona essa verificação
            }
    
            for (Playlist p : UtilizadorAtual.getPlaylistsPrivadas()) {
                if (p.getNome().equalsIgnoreCase(nome)) {
                    return p;
                }
            }
        }
    
        return null;
    }
    
    
    public Musica procurarMusicaEmTodosAlbuns(String nomeMusica) {
        for (Album album : albuns.values()) {
            for (Musica m : album.getMusicas()) {
                if (m.getNome().equalsIgnoreCase(nomeMusica)) {
                    return m.clone();
                }
            }
        }
        return null;
    }


    
    public boolean musicaEstaNosFavoritos() {
        Musica musica = getMusicaAtual();
        if (UtilizadorAtual == null || musica == null) return false;
    
        PlaylistFavoritos favoritos = UtilizadorAtual.getFavoritos();
        return favoritos.getMusicas().contains(musica);
    }
    
    public void adicionarOuRemoverFavorito() throws ErroGuardarFicheiroException {
        Musica musica = getMusicaAtual();
        if (UtilizadorAtual == null || musica == null) return;
    
        PlaylistFavoritos favoritos = UtilizadorAtual.getFavoritos();
    
        System.out.println("DEBUG: Música atual = " + musica.getNome());
        for (Musica m : favoritos.getMusicas()) {
            System.out.println("DEBUG: Na playlist = " + m.getNome() + " | Igual? " + m.equals(musica));
        }

        if (favoritos.getMusicas().contains(musica)) {
            favoritos.removerMusica(musica);
            notificarObservers("USER:Musica removida dos favoritos.");
        } else {
            favoritos.adicionarMusica(musica);
            notificarObservers("USER:Musica adicionada aos favoritos.");
        }
    
        UtilizadorAtual.setFavoritos(favoritos);
        guardarUtilizadores();
    }
    

        

    public Musica getMusicaAtual() {
        return conteudoEmReproducao != null ? conteudoEmReproducao.getMusicaAtual() : null;
    }

    public void avancarMusica() {
        if (conteudoEmReproducao != null)
            conteudoEmReproducao.avancar(UtilizadorAtual);
    }

    public void retrocederMusica() {
        if (conteudoEmReproducao != null)
            conteudoEmReproducao.retroceder(UtilizadorAtual);
    }

    public void iniciarReproducao(String tipo, String id, String modo) {
        if (UtilizadorAtual == null)
            throw new IllegalStateException("Nenhum utilizador com sessão ativa.");
    
        Playable conteudo;
        switch (tipo.toLowerCase()) {
            case "album" -> {
                conteudo = procurarAlbum(id);
                if (conteudo == null) throw new IllegalArgumentException("Álbum não encontrado: " + id);
            }
            case "playlist" -> {
                conteudo = procurarPlaylist(id);
                if (conteudo == null) throw new IllegalArgumentException("Playlist não encontrada: " + id);
            }
            case "musica" -> {
                Musica m = procurarMusicaEmTodosAlbuns(id);
                if (m == null) throw new IllegalArgumentException("Música não encontrada: " + id);
                conteudo = new Playlist("Música única: " + id, List.of(m));
            }
            default -> throw new IllegalArgumentException("Tipo de conteúdo inválido: " + tipo);
        }
    
        if ("aleatorio".equalsIgnoreCase(modo)) {
            conteudo.reproduzirAleatorio(UtilizadorAtual);
        } else {
            conteudo.reproduzirNormal(UtilizadorAtual);
        }
    
        // Guarda o conteúdo em reprodução no estado do utilizador ou da fachada
        this.conteudoEmReproducao = conteudo;
    }

    public boolean musicaAtualEhExplicita() {
        Musica m = getMusicaAtual();
        return m instanceof MusicaExplicita;
    }
    
    
    public boolean musicaAtualEhMultimedia() {
        Musica m = getMusicaAtual();
        return m instanceof MusicaMultimedia;
    }
    
    public String getLinkMusicaAtual() {
        Musica m = getMusicaAtual();
        if (m instanceof MusicaMultimedia) {
            MusicaMultimedia mm = (MusicaMultimedia) m;
            return mm.getVideoUrl();
        }
        return null; 
    }

    public String getNomeMusicaAtual() {
        return getMusicaAtual().getNome();
    }

    public String getLetraMusicaAtual(){
        return getMusicaAtual().getLetra();
    }


    
    
    
    //------------------------ESTATISTICAS-------------------------------------------//

    //1
    public String musicaMaisReproduzida() {
        
        Musica maisOuvida = null;
        int max = -1;
    
        for (Album album : albuns.values()) {
            for (Musica m : album.getMusicas()) {
                if (m.getContador() > max) {
                    max = m.getContador();
                    maisOuvida = m;
                }
            }
        }
    
        return (maisOuvida != null) ? maisOuvida.getNome() : null;
    }
    
    //2
    public String interpreteMaisOuvido(){
        
        Musica maisOuvida = null;
        int max = -1;

        for(Album album : albuns.values()){
            for(Musica m : album.getMusicas()){
                if(m.getContador() > max){
                    max = m.getContador();
                    maisOuvida = m;
                }
            }
        }
        return (maisOuvida != null) ? maisOuvida.getArtista() : null;
    }
    
    //3
    public String utilizadorMaisAtivo(LocalDate inicio, LocalDate fim) {
        return utilizadores.values().stream()
            .map(u -> Map.entry(u.getNome(), (int) u.getHistorico().stream()
                .filter(h -> (inicio == null || !h.getData().isBefore(inicio)) &&
                             (fim == null || !h.getData().isAfter(fim)))
                .count()))
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(null);
    }

    //4
    public String utilizadorMaisPontos(){

        Utilizador maisPontos = null;
        int max = -1;

        for(Utilizador utilizadores : utilizadores.values()){
            if(utilizadores.getPlano().getPontos() > max){
                max = utilizadores.getPlano().getPontos();
                maisPontos = utilizadores;
            }
        }
        return (maisPontos != null) ? maisPontos.getNome() + " (" + maisPontos.getEmail() + ")" : null;
    }

    //5
    public String generoMaisOuvido(){
        
        Musica maisOuvida = null;
        int max = -1;

        for(Album album : albuns.values()){
            for(Musica m : album.getMusicas()){
                if(m.getContador() > max){
                    max = m.getContador();
                    maisOuvida = m;
                }
            }
        }
        return (maisOuvida != null) ? maisOuvida.getGenero() : null;
    }

    //6
    public int numeroDePlaylists() {
        return playlists.size();
    }

    //7
    public String utilizadorMaisPlaylists() {
        Utilizador maisPlaylists = null;
        int max = -1;
    
        for (Utilizador u : utilizadores.values()) {
            int totalPlaylists = u.getPlaylistsPrivadas().size();
            if (totalPlaylists > max) {
                max = totalPlaylists;
                maisPlaylists = u;
            }
        }
    
        return (maisPlaylists != null) ? maisPlaylists.getNome() : "Nenhum utilizador encontrado.";
    }
    
    
}


