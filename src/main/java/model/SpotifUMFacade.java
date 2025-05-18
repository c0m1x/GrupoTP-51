package model;
import Data.*;
import exceptions.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;
import observer.*;

/**
 * Classe que representa a fachada principal do sistema SpotifUM.
 * Atua como ponto de entrada para gerir utilizadores, álbuns e playlists.
 * Responsável por operações de login, criação de utilizadores, 
 * adição de playlists, reprodução de faixas e persistência de dados.
 */
public class SpotifUMFacade extends ObservableM implements Serializable {
    private Playable conteudoEmReproducao;
    private Utilizador UtilizadorAtual;
    private Map<String, Utilizador> utilizadores;
    private Map<String, Album> albuns;
    private Map<String, Playlist> playlists;

    private static final String FICHEIRO_UTILIZADORES = "utilizadores.bin";
    private static final String FICHEIRO_ALBUNS = "albuns.bin";
    private static final String FICHEIRO_PLAYLISTS = "playlists.bin";

    /**
     * Construtor por omissão. Inicializa as estruturas de dados.
     */
    public SpotifUMFacade() {
        try {
            this.utilizadores = DadosData.carregarDeFicheiroBinario(FICHEIRO_UTILIZADORES);
            this.notificarObservers("MAIN:Utilizadores carregados com sucesso");
        } catch (ErroCarregarFicheiroException e) {
            this.utilizadores = new HashMap<>();
        }
    
        try {
            this.albuns = DadosData.carregarDeFicheiroBinario(FICHEIRO_ALBUNS);
            this.notificarObservers("MAIN:Albuns carregados com sucesso");
        } catch (ErroCarregarFicheiroException e) {
            this.albuns = new HashMap<>();
        }
    
        try {
            this.playlists = DadosData.carregarDeFicheiroBinario(FICHEIRO_PLAYLISTS);
            this.notificarObservers("MAIN:Playlists carregadas com sucesso");
        } catch (ErroCarregarFicheiroException e) {
            this.playlists = new HashMap<>();
        }
    
        this.UtilizadorAtual = null;
    }

    /**
    * Autentica um utilizador no sistema.
    *
    * @param email Email do utilizador a autenticar
    * @throws UtilizadorNaoExisteException Se o utilizador com o email fornecido não existir
    */
    public void login(String email) throws UtilizadorNaoExisteException {
        Utilizador u = utilizadores.get(email);
        if (u != null) {
            this.UtilizadorAtual = u;
            this.notificarObservers("MAIN:Login efetuado com sucesso");
        } else {
            throw new UtilizadorNaoExisteException("Utilizador não encontrado.");
        }
    }

    /**
    * Guarda a informação dos utilizadores num ficheiro binário.
    *
    * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar os dados
    */
    public void guardarUtilizadores() throws ErroGuardarFicheiroException {
        DadosData.guardarEmFicheiroBinario(FICHEIRO_UTILIZADORES, this.utilizadores);
    }
    
    /**
    * Devolve uma cópia do mapa de utilizadores.
    *
    * @return Mapa com os utilizadores (clonados) indexados por email
    */
    public Map<String, Utilizador> getUtilizadorMap() {
        Map<String, Utilizador> res = new HashMap<>();
        for (Map.Entry<String, Utilizador> entry : this.utilizadores.entrySet()) {
            res.put(entry.getKey(), entry.getValue().clone());
        }
        return res;
    }

    
    /**
    * Verifica se existe um utilizador com o email especificado.
    *
    * @param email Email a verificar
    * @return true se existir, false caso contrário
    */
    public boolean existeUtilizador(String email) {
        return utilizadores.containsKey(email);
    }

    /**
     * Regista um novo utilizador no sistema.
     *
     * @param nome  Nome do utilizador
     * @param email Email do utilizador (chave única)
     * @param morada Morada do utilizador
     * @param plano Plano de subscrição ("Premium" ou outro)
     */
    public void criarUtilizador(String nome, String email, String morada, PlanoSubscricao plano) throws UtilizadorExisteException, ErroGuardarFicheiroException{
        if (existeUtilizador(email)) {
            throw new UtilizadorExisteException("Já existe um utilizador com esse email.");
        }
        Utilizador u = new Utilizador(nome, email, morada, plano);
        utilizadores.put(email, u.clone());
        guardarUtilizadores();
        this.notificarObservers("MAIN:Utilizador criado com sucesso");
    }
    

    /**
    * Lista todos os utilizadores registados e envia a informação aos observadores.
    * Caso não existam utilizadores registados, notifica os observadores com uma mensagem apropriada.
    */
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


    /**
    * Verifica se o utilizador atual pode criar uma playlist.
    *
    * @return true se puder criar, false caso contrário
    * @throws UtilizadorNaoPodeCriarPlaylistException Se o utilizador atual não estiver autorizado a criar playlists
    */
    public boolean podeUtilizadorCriarPlaylist() throws UtilizadorNaoPodeCriarPlaylistException{
        if(UtilizadorAtual != null && UtilizadorAtual.podeCriarPlaylist()){
            return true;
        }else{
            throw new UtilizadorNaoPodeCriarPlaylistException("O plano deste Utilizador não permite criar playlists");
        }
    }

    /**
    * Devolve uma cópia do utilizador atualmente autenticado.
    *
    * @return Clone do utilizador atual, ou null se não houver nenhum autenticado
    */
    public Utilizador getUtilizadorAtual() {
        if (this.UtilizadorAtual == null) return null;
        return this.UtilizadorAtual.clone(); 
    }
    
    /**
    * Obtém os pontos do plano do utilizador atualmente autenticado.
    *
    * @return Número de pontos do plano
    * @throws UtilizadorNaoExisteException Se não houver utilizador autenticado
    */
    public int getPontosUtilizadorAtual() throws UtilizadorNaoExisteException{
        if (UtilizadorAtual == null) throw new UtilizadorNaoExisteException ("Nenhum utilizador com sessão iniciada.");
        return UtilizadorAtual.getPlano().getPontos();
    }
    
    

    /**
    * Guarda o mapa de álbuns num ficheiro binário.
    *
    * @throws ErroGuardarFicheiroException Se ocorrer um erro durante a gravação do ficheiro
    */
    public void guardarAlbuns() throws ErroGuardarFicheiroException{
        DadosData.guardarEmFicheiroBinario(FICHEIRO_ALBUNS, this.albuns);
    }

    /**
    * Cria um novo álbum com um conjunto de músicas.
    *
    * @param nome Nome do álbum
    * @param artista Nome do artista
    * @param dadosMusicas Lista com os dados das músicas
    * @throws AlbumExisteException Se já existir um álbum com o mesmo nome
    * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar o ficheiro
    */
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

    /**
    * Cria uma instância de música a partir de dados.
    *
    * @param dados Lista com os atributos da música
    * @return Instância de Musica ou MusicaMultimedia, consoante os dados
    */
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
            return new Musica(nome, artista, nomeEditora, letra, notas, genero, duracao);
        }

        return musicaBase;
    }
    
    
    /**
     * Lista todos os álbuns registados com as respetivas músicas e envia para os observadores.
     */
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
    
    /**
    * Procura e devolve um álbum pelo seu nome.
    *
    * @param nome Nome do álbum
    * @return Álbum correspondente ou null se não existir
    */
    public Album procurarAlbum(String nome) {
        return albuns.get(nome);
    }


    /**
    * Procura uma música dentro de um álbum específico.
    *
    * @param nomeAlbum Nome do álbum
    * @param nomeMusica Nome da música
    * @return Música encontrada
    * @throws AlbumNaoExisteException Se o álbum não existir
    * @throws MusicaNaoExisteException Se a música não existir no álbum
    */
    public Musica procurarMusica(String nomeAlbum, String nomeMusica) throws AlbumNaoExisteException, MusicaNaoExisteException {
        Album album = albuns.get(nomeAlbum);
        if (album == null) {
            throw new AlbumNaoExisteException("Álbum não encontrado: ");
        }

        for (Musica m : album.getMusicas()) {
            if (m.getNome().equalsIgnoreCase(nomeMusica)) {
                return m; 
            }
        }

        throw new MusicaNaoExisteException("Música não encontrada");
    }


    /**
    * Adiciona um álbum da biblioteca do sistema ao utilizador atual, se este tiver um plano premium.
    *
    * @param nomeAlbum Nome do álbum a adicionar
    * @throws AlbumNaoExisteException Se o álbum não existir
    * @throws PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException Se o plano do utilizador não permitir adicionar playlists do sistema
    * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar os dados do utilizador
    * @throws AlbumExisteException Se o álbum já estiver na biblioteca do utilizador
    */
    public void adicionarAlbumABiblioteca(String nomeAlbum)throws AlbumNaoExisteException,
    PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException,ErroGuardarFicheiroException,AlbumExisteException{
        
        Album a = albuns.get(nomeAlbum);
        
        if (a == null) throw new AlbumNaoExisteException ("Playlist não encontrada.");
        
        if (!(UtilizadorAtual.getPlano() instanceof PremiumBase || UtilizadorAtual.getPlano() instanceof PremiumTop))
            throw new PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException
            ("Apenas utilizadores premium podem adicionar playlists do sistema.");
        
        UtilizadorAtual.adicionarAlbum(a);
        guardarUtilizadores();
        this.notificarObservers("USER:Playlist adicionada com sucesso ao User");
    }

    
    /**
     * Guarda as playlists num ficheiro binário.
     *
     * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar o ficheiro
     */
    public void guardarPlaylists() throws ErroGuardarFicheiroException{
            DadosData.guardarEmFicheiroBinario(FICHEIRO_PLAYLISTS, playlists);
        }

    
    /**
     * Cria uma nova playlist com um conjunto de músicas.
     *
     * @param nome Nome da playlist
     * @param dadosMusicas Lista com os dados das músicas
     * @param publica Indica se a playlist é pública ou privada
     * @throws PlanoSoPermiteCriarPlaylistsPrivadasException Se o plano do utilizador não permitir criar playlists públicas
     * @throws AlbumNaoExisteException Se o álbum não existir
     * @throws MusicaNaoExisteException Se a música não existir no álbum
     * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar o ficheiro
     * @throws PlaylistErroException Se ocorrer um erro ao criar a playlist
     * @throws PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException Se o plano do utilizador não permitir adicionar playlists do sistema
     */
    public void criarPlaylist(String nome, List<String> dadosMusicas, boolean publica)
            throws PlanoSoPermiteCriarPlaylistsPrivadasException,
                   AlbumNaoExisteException, MusicaNaoExisteException , ErroGuardarFicheiroException,PlaylistErroException,
                   PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException{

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

    

    /**
     * Cria uma nova playlist pública com um conjunto de músicas.
     *
     * @param nome Nome da playlist
     * @param musicasRef Lista com referências às músicas (álbum e título)
     * @throws PlaylistErroException Se ocorrer um erro ao criar a playlist
     * @throws AlbumNaoExisteException Se o álbum não existir
     * @throws MusicaNaoExisteException Se a música não existir no álbum
     * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar o ficheiro
     */
    public void criarPlaylistPublicaAdmin(String nome, List<List<String>> musicasRef)
        throws PlaylistErroException, AlbumNaoExisteException, MusicaNaoExisteException,ErroGuardarFicheiroException {

        List<Musica> musicas = new ArrayList<>();

        for (List<String> ref : musicasRef) {
            if (ref.size() < 2) continue; 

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

    /**
     * Lista todas as playlists registadas e envia a informação aos observadores.
     * Caso não existam playlists registadas, notifica os observadores com uma mensagem apropriada.
     */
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
    

    /**
     * Lista a biblioteca pessoal do utilizador atual, incluindo playlists privadas e álbuns pessoais.
     * Caso não existam playlists ou álbuns, notifica os observadores com uma mensagem apropriada.
     */
    public void listarBiblioteca() {
        if (UtilizadorAtual == null) {
            notificarObservers("Utilizador não encontrado.");
            return;
        }
        List<Playlist> priv = UtilizadorAtual.getPlaylistsPrivadas();
        List<Album> albuns = UtilizadorAtual.getAlbunsPrivados();
        PlaylistFavoritos fav = UtilizadorAtual.getFavoritos();
    
        boolean temPlaylists = !priv.isEmpty();
        boolean temAlbuns = !albuns.isEmpty();
        boolean temFavoritos = fav != null && !fav.getMusicas().isEmpty();
    
        StringBuilder sb = new StringBuilder();
        sb.append("Biblioteca pessoal de ").append(UtilizadorAtual.getNome()).append(":\n");
    
        if (temPlaylists) {
            sb.append("\nPlaylists privadas:\n");
            for (Playlist p : priv) {
                sb.append("- ").append(p.getNome())
                  .append(" (").append(p.getMusicas().size()).append(" músicas)\n");
            }
        }
    
        if (temFavoritos) {
            sb.append("- Favoritos (").append(fav.getMusicas().size()).append(" músicas)\n");
        }
    
        if (!temPlaylists && !temFavoritos) {
            sb.append("\nℹ️ O utilizador não tem playlists privadas.\n");
        }
    
        if (temAlbuns) {
            sb.append("\nÁlbuns pessoais:\n");
            for (Album a : albuns) {
                sb.append("- ").append(a.getNome())
                  .append(" (").append(a.getMusicas().size()).append(" músicas)\n");
            }
        } else {
            sb.append("\nO utilizador não tem álbuns pessoais.\n");
        }
    
        notificarObservers("USER:" + sb.toString());
    }
    
    
    
    /**
     * Adiciona uma playlist do sistema à biblioteca do utilizador atual.
     *
     * @param nomePlaylist Nome da playlist a adicionar
     * @throws PlaylistNaoExisteException Se a playlist não existir
     * @throws PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException Se o plano do utilizador não permitir adicionar playlists do sistema
     * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar os dados do utilizador
     * @throws PlaylistErroException Se ocorrer um erro ao adicionar a playlist
     */
    public void adicionarPlaylistDoSistemaAoUtilizador(String nomePlaylist) throws PlaylistNaoExisteException,
    PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException,ErroGuardarFicheiroException,PlaylistErroException{
        
        Playlist p = playlists.get(nomePlaylist);
        
        if (p == null) throw new PlaylistNaoExisteException ("Playlist não encontrada.");
        
        if (!(UtilizadorAtual.getPlano() instanceof PremiumBase || UtilizadorAtual.getPlano() instanceof PremiumTop))
            throw new PlanoNaoPermiteAdicionarPlaylistsDoSistemaAoUserException
            ("Apenas utilizadores premium podem adicionar playlists do sistema.");
        
        UtilizadorAtual.adicionarPlaylist(p);
        guardarUtilizadores();
        this.notificarObservers("USER:Playlist adicionada com sucesso ao User");
    }

    /**
     * Procura uma playlist pelo seu nome.
     *
     * @param nome Nome da playlist
     * @return Playlist correspondente ou null se não existir
     */
    public Playlist procurarPlaylist(String nome) {
        if (playlists.containsKey(nome)) {
            return playlists.get(nome);
        }
    
        if (UtilizadorAtual != null) {
            if ("Favoritos".equalsIgnoreCase(nome)) {
                return UtilizadorAtual.getFavoritos();
            }
    
            for (Playlist p : UtilizadorAtual.getPlaylistsPrivadas()) {
                if (p.getNome().equalsIgnoreCase(nome)) {
                    return p;
                }
            }
        }
    
        return null;
    }
    
    
    /**
     * Procura uma música em todos os álbuns registados.
     *
     * @param nomeMusica Nome da música a procurar
     * @return Música correspondente ou null se não existir
     */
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


    
    /**
     * Verifica se a música atual está na lista de favoritos do utilizador.
     *
     * @return true se a música estiver nos favoritos, false caso contrário
     */
    public boolean musicaEstaNosFavoritos() {
        Musica musica = getMusicaAtual();
        if (UtilizadorAtual == null || musica == null) return false;
    
        PlaylistFavoritos favoritos = UtilizadorAtual.getFavoritos();
        return favoritos.getMusicas().contains(musica);
    }
    

    /**
     * Adiciona ou remove a música atual da lista de favoritos do utilizador.
     *
     * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar os dados do utilizador
     */
    public void adicionarOuRemoverFavorito() throws ErroGuardarFicheiroException {
        Musica musica = getMusicaAtual();
        if (UtilizadorAtual == null || musica == null) return;
    
        PlaylistFavoritos favoritos = UtilizadorAtual.getFavoritos();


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
    

    /**
     * Adiciona uma música à lista de favoritos do utilizador atual.
     *
     * @param musica Música a adicionar
     * @throws ErroGuardarFicheiroException Se ocorrer um erro ao guardar os dados do utilizador
     */
    public Musica getMusicaAtual() {
        return conteudoEmReproducao != null ? conteudoEmReproducao.getMusicaAtual() : null;
    }

    /**
     * Avança a música atual na reprodução.
     */
    public void avancarMusica() {
        if (conteudoEmReproducao != null)
            conteudoEmReproducao.avancar(UtilizadorAtual);
    }


    /**
     * Retrocede a música atual na reprodução.
     */
    public void retrocederMusica() {
        if (conteudoEmReproducao != null)
            conteudoEmReproducao.retroceder(UtilizadorAtual);
    }


    /**
     * Inicia a reprodução de um conteúdo (álbum, playlist ou música) para o utilizador atual.
     *
     * @param tipo Tipo de conteúdo ("album", "playlist" ou "musica")
     * @param id Identificador do conteúdo (nome do álbum ou playlist)
     * @param modo Modo de reprodução ("normal" ou "aleatorio")
     * @throws AlbumNaoExisteException Se o álbum não existir
     * @throws PlaylistNaoExisteException Se a playlist não existir
     * @throws MusicaNaoExisteException Se a música não existir
     */
    public void iniciarReproducao(String tipo, String id, String modo) throws AlbumNaoExisteException,
    PlaylistNaoExisteException,MusicaNaoExisteException{
        if (UtilizadorAtual == null)
            throw new IllegalStateException("Nenhum utilizador com sessão ativa.");
    
        Playable conteudo;
        switch (tipo.toLowerCase()) {
            case "album" -> {
                conteudo = procurarAlbum(id);
                if (conteudo == null) throw new AlbumNaoExisteException ("Álbum não encontrado: " + id);
            }
            case "playlist" -> {
                conteudo = procurarPlaylist(id);
                if (conteudo == null) throw new PlaylistNaoExisteException("Playlist não encontrada: " + id);
            }
            case "musica" -> {
                Musica m = procurarMusicaEmTodosAlbuns(id);
                if (m == null) throw new MusicaNaoExisteException("Música não encontrada: " + id);
                conteudo = new Playlist("Música única: " + id, List.of(m));
            }
            default -> throw new IllegalArgumentException("Tipo de conteúdo inválido: " + tipo);
        }
    
        if ("aleatorio".equalsIgnoreCase(modo)) {
            conteudo.reproduzirAleatorio(UtilizadorAtual);
        } else {
            conteudo.reproduzirNormal(UtilizadorAtual);
        }
    
        this.conteudoEmReproducao = conteudo;
    }


    /**
     * Verifica se a música atual é explícita.
     *
     * @return true se a música for explícita, false caso contrário
     */
    public boolean musicaAtualEhExplicita() {
        Musica m = getMusicaAtual();
        return m instanceof MusicaExplicita;
    }
    
    
    /**
     * Verifica se a música atual é multimédia.
     *
     * @return true se a música for multimédia, false caso contrário
     */
    public boolean musicaAtualEhMultimedia() {
        Musica m = getMusicaAtual();
        return m instanceof MusicaMultimedia;
    }
    

    /**
     * Verifica se a música atual é uma playlist.
     *
     * @return true se a música for uma playlist, false caso contrário
     */
    public String getLinkMusicaAtual() {
        Musica m = getMusicaAtual();
        if (m instanceof MusicaMultimedia) {
            MusicaMultimedia mm = (MusicaMultimedia) m;
            return mm.getVideoUrl();
        }
        return null; 
    }


    /**
     * Verifica se a música atual é uma playlist.
     *
     * @return true se a música for uma playlist, false caso contrário
     */
    public String getNomeMusicaAtual() {
        Musica atual = getMusicaAtual();
        return (atual != null) ? atual.getNome() : "Nenhuma música em reprodução";
    }
    

    /**
     * Verifica se a música atual é uma playlist.
     *
     * @return true se a música for uma playlist, false caso contrário
     */
    public String getLetraMusicaAtual(){
        Musica atual = getMusicaAtual();
        if (atual == null) {
            return "Nenhuma música em reprodução";
        }
        return atual.getLetra();
    }


    
    //------------------------ESTATISTICAS-------------------------------------------//

    //1
    /**
     * Devolve o nome da música mais reproduzida em todos os álbuns.
     *
     * @return Nome da música mais reproduzida ou null se não houver músicas
     */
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
    /**
     * Devolve o nome do artista da música mais reproduzida em todos os álbuns.
     *
     * @return Nome do artista da música mais reproduzida ou null se não houver músicas
     */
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
    /**
     * Devolve o nome do utilizador mais ativo no sistema, considerando o histórico de reprodução.
     *
     * @param inicio Data de início do período a considerar (null para sem limite inferior)
     * @param fim Data de fim do período a considerar (null para sem limite superior)
     * @return Nome do utilizador mais ativo ou null se não houver utilizadores
     */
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
    /**
     * Devolve o nome do utilizador com mais pontos acumulados no sistema.
     *
     * @return Nome do utilizador com mais pontos ou null se não houver utilizadores
     */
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
    /**
     * Devolve o género da música mais reproduzida em todos os álbuns.
     *
     * @return Género da música mais reproduzida ou null se não houver músicas
     */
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
    /**
     * Devolve o número total de playlists registadas no sistema.
     *
     * @return Número total de playlists
     */
    public int numeroDePlaylists() {
        return playlists.size();
    }

    //7
    /**
     * Devolve o nome do utilizador com mais playlists privadas.
     *
     * @return Nome do utilizador com mais playlists ou null se não houver utilizadores
     */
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


