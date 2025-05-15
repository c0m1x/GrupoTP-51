package view;

import java.util.*;
import controller.ControllerAdmin;
import exceptions.ErroGuardarFicheiroException;
import observer.*;



public class AdminView implements ObserverM {
    private static final Scanner scanner = new Scanner(System.in);
    private ControllerAdmin controlador;

    public AdminView(ControllerAdmin controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this);
    }

    public void correrMenu() {
        boolean voltar = false;
        while (!voltar) {
            String escolha = mostrarMenuAdministrador();
            controlador.escolherOpcao(escolha);
            if (escolha.equals("0")) voltar = true;
        }
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg) {
            switch (msg) {
                case "PEDIR_DADOS_ALBUM" -> {
                    try {
                        processarCriacaoAlbum();
                    } catch (ErroGuardarFicheiroException e) {
                        System.out.println("Erro ao guardar o álbum");
                    }
                }
                case "PEDIR_DADOS_PLAYLIST" -> {
                    try {
                        processarCriacaoPlaylist();
                    } catch (ErroGuardarFicheiroException e) {
                        System.out.println("Erro ao guardar a playlist");
                    }
                }
                
                case "LISTAR_UTILIZADORES" -> controlador.listarUtilizadores();
                case "LISTAR_ALBUNS" -> controlador.listarAlbuns();
                case "LISTAR_PLAYLISTS" -> controlador.listarPlaylists();
                case "MENU_ESTATISTICAS" -> controlador.iniciarViewStats();
                case "SAIR_ADMIN" -> System.out.println("🔙 A voltar ao menu principal...");
                case "OPCAO_INVALIDA_ADMIN" -> mostrarOpcaoInvalida();
    
                case "PLAYLIST_ERRO" -> System.out.println("Erro ao criar playlist");
                case "Playlist criada com sucesso" -> System.out.println("Playlist criada com sucesso!");
                case "ALBUM_EXISTE" -> System.out.println("Já existe um álbum com esse nome.");
                case "ALBUM_NAO_ENCONTRADO" -> System.out.println("Álbum não encontrado.");
                case "MUSICA_NAO_ENCONTRADA" -> System.out.println("Música não encontrada.");
                case "Album criado com sucesso" -> System.out.println("Álbum criado com sucesso!");
                
                default -> {
                    String content = msg;
                    if (msg.startsWith("MAIN:") || msg.startsWith("ADMIN:") || msg.startsWith("USER:")) {
                        content = msg.substring(msg.indexOf(":") + 1); // tira o prefixo
                    }
                
                    if (content.startsWith("\n📋 Lista de utilizadores") ||
                        content.startsWith("\n📀 Lista de álbuns") ||
                        content.startsWith("\n🎶 Lista de playlists") ||
                        content.startsWith("ℹ️ Nenhum Utilizador") ||
                        content.startsWith("ℹ️ Nenhum Álbum") ||
                        content.startsWith("ℹ️ Nenhuma Playlist")) {
                
                        System.out.println(content);
                    } else {
                        System.out.println("Mensagem desconhecida: " + msg);
                    }
                }
            }
        }
    }

    // ---------- MENUS PRINCIPAIS ----------
    public static String mostrarMenuAdministrador() {
        System.out.println("\n🔧 Modo Administrador:");
        System.out.println("1. Adicionar álbum");
        System.out.println("2. Criar playlist");
        System.out.println("3. Listar utilizadores");
        System.out.println("4. Listar albuns");
        System.out.println("5. Listar Playlists");
        System.out.println("6. Estatísticas");
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }

    public static List<String> mostrarAdicionarAlbum() {
        List<String> dados = new ArrayList<>();
        System.out.println("\n💿 Adicionar novo álbum");
        System.out.print("Nome do álbum: ");
        dados.add(scanner.nextLine());
        System.out.print("Artista: ");
        dados.add(scanner.nextLine());
        return dados;
    }

    public static List<String> mostrarCriarPlaylistAdmin() {
        List<String> dados = new ArrayList<>();
        System.out.println("\n📻 Criar nova playlist");
        System.out.print("Nome da playlist: ");
        dados.add(scanner.nextLine());

        boolean adicionarMais = true;
        while (adicionarMais) {
            System.out.print("Nome do álbum da música: ");
            dados.add(scanner.nextLine());
            System.out.print("Nome da música a adicionar: ");
            dados.add(scanner.nextLine());

            System.out.print("➕ Adicionar outra música? (s/n): ");
            if (!scanner.nextLine().equalsIgnoreCase("s")) {
                adicionarMais = false;
            }
        }
        return dados;
    }

    public static List<String> mostrarAdicionarMusica() {
        List<String> dados = new ArrayList<>();

        System.out.print("🎵 Título da música: ");
        dados.add(scanner.nextLine());

        System.out.print("🎤 Artista: ");
        dados.add(scanner.nextLine());

        System.out.print("🏷️ Nome da editora: ");
        dados.add(scanner.nextLine());

        System.out.print("📝 Letra: ");
        dados.add(scanner.nextLine());

        System.out.print("🎼 Notas musicais: ");
        dados.add(scanner.nextLine());

        System.out.print("🎧 Género: ");
        dados.add(scanner.nextLine());

        String duracao;
        while (true) {
            System.out.print("⏱️ Duração (em minutos, ex: 3.5): ");
            duracao = scanner.nextLine();
            try {
                Double.parseDouble(duracao);
                break;
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Duração inválida. Insira um número (ex: 2.75).");
            }
        }
        dados.add(duracao);

        return dados;
    }

    // ---------- MENUS SECUNDÁRIOS ----------
    private void processarCriacaoAlbum() throws ErroGuardarFicheiroException{
        List<String> dadosAlbum = mostrarAdicionarAlbum();
        String nome = dadosAlbum.get(0);
        String artista = dadosAlbum.get(1);
    
        List<List<String>> dadosMusicas = new ArrayList<>();
    
        boolean adicionarMais = true;
        while (adicionarMais) {
            List<String> dadosMusica = mostrarAdicionarMusica();
            String explicitaStr = perguntarSeMusicaExplicita();
            String multimediaStr = perguntarSeMusicaMultimedia();
            String url = multimediaStr.equalsIgnoreCase("s") ? perguntarUrlMusica() : "";
    
            dadosMusica.add(explicitaStr); // posição 7
            dadosMusica.add(url);          // posição 8
    
            dadosMusicas.add(dadosMusica);
            adicionarMais = perguntarSeAdicionaMaisMusica().equalsIgnoreCase("s");
        }
    
        controlador.processarCriarAlbum(nome, artista, dadosMusicas);
    }

    private void processarCriacaoPlaylist() throws ErroGuardarFicheiroException{
        List<String> dadosPlaylist = mostrarCriarPlaylistAdmin();
        String nome = dadosPlaylist.get(0);
    
        List<List<String>> musicasRef = new ArrayList<>();
    
        for (int i = 1; i < dadosPlaylist.size(); i += 2) {
            if (i + 1 >= dadosPlaylist.size()) break;
    
            List<String> ref = new ArrayList<>();
            ref.add(dadosPlaylist.get(i));     // Nome do álbum
            ref.add(dadosPlaylist.get(i + 1)); // Título da música
            musicasRef.add(ref);
        }
    
        controlador.processarCriarPlaylist(nome, musicasRef);
    }
    
    

    // ---------- MÉTODOS AUXILIARES ----------
    
    public static void mostrarOpcaoInvalida() {
        System.out.println("❌ Opção inválida. Tente novamente.");
    }


    public static String perguntarSeAdicionaMaisMusica() {
        System.out.print("➕ Deseja adicionar outra música? (s/n): ");
        return scanner.nextLine().trim();
    }

    public static String perguntarSeMusicaExplicita() {
        System.out.print("⚠️ A música é explícita? (s/n): ");
        return scanner.nextLine().trim();
    }

    public static String perguntarSeMusicaMultimedia() {
        System.out.print("A música tem vídeo associado? (s/n): ");
        return scanner.nextLine();
    }

    public static String perguntarUrlMusica() {
        System.out.print("Insira o URL do vídeo: ");
        return scanner.nextLine();
    }
}