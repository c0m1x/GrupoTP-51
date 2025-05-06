package view;

import java.util.*;
import controller.ControllerAdmin;
import model.*;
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
        System.out.println("DEBUG: View recebeu update com dados: " + dados);
        
        if (dados instanceof String msg) {
            System.out.println("DEBUG: Dados são uma String: " + msg);
            
            if (msg.startsWith("MSG:")) {
                System.out.println("DEBUG: Mensagem começa com MSG:");
                System.out.println(msg.substring(4));
                return;
            }
    
            if (msg.startsWith("Lista de playlists")) {
                System.out.println(msg);
            }

            if (msg.equals("NENHUMA_PLAYLIST")) {
                System.out.println("DEBUG: Mensagem é NENHUMA_PLAYLIST");
                System.out.println("ℹ️ Nenhuma playlist criada.");
                return;
            }
    
            switch (msg) {
                case "PEDIR_DADOS_ALBUM" -> processarCriacaoAlbum();
                case "PEDIR_DADOS_PLAYLIST" -> processarCriacaoPlaylist();
                case "LISTAR_UTILIZADORES" -> controlador.listarUtilizadores();
                case "LISTAR_ALBUNS" -> controlador.listarAlbuns();
                case "LISTAR_PLAYLISTS" -> controlador.listarPlaylists();
                case "SAIR_ADMIN" -> System.out.println("🔙 A voltar ao menu principal...");
                case "OPCAO_INVALIDA_ADMIN" -> mostrarOpcaoInvalida();


                case "Album criado com sucesso" -> System.out.println("✅ Álbum criado com sucesso!");
                case "Playlist criada com sucesso" -> System.out.println("✅ Playlist criada com sucesso!");
                case "Album existe" -> System.out.println("❌ Já existe um álbum com esse nome.");
                case "Nenhum Utilizador Registado" -> System.out.println("⚠️ Não há utilizadores registados.");
                case "ALBUM_NAO_ENCONTRADO" -> System.out.println("⚠️ Álbum não encontrado.");
                
                default -> {
                    System.out.println("DEBUG: Nenhum caso correspondeu, caiu no default");
                    System.out.println("Mensagem desconhecida: " + msg);
                }
            }
        } else {
            System.out.println("DEBUG: Dados não são uma String");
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
    private void processarCriacaoAlbum() {
        List<String> dadosAlbum = mostrarAdicionarAlbum();
        String nome = dadosAlbum.get(0);
        String artista = dadosAlbum.get(1);
        List<Musica> musicas = new ArrayList<>();

        boolean adicionarMais = true;
        while (adicionarMais) {
            List<String> dadosMusica = mostrarAdicionarMusica();
            String explicitaStr = perguntarSeMusicaExplicita();
            String multimediaStr = perguntarSeMusicaMultimedia();
            String url = multimediaStr.equalsIgnoreCase("s") ? perguntarUrlMusica() : "";

            try {
                Musica m = new Musica(
                    dadosMusica.get(0), dadosMusica.get(1), dadosMusica.get(2),
                    dadosMusica.get(3), dadosMusica.get(4), dadosMusica.get(5),
                    Double.parseDouble(dadosMusica.get(6)),
                    explicitaStr.equalsIgnoreCase("s"), url
                );
                musicas.add(m);
            } catch (Exception e) {
                System.out.println("❌ Erro ao criar música: " + e.getMessage());
            }

            adicionarMais = perguntarSeAdicionaMaisMusica().equalsIgnoreCase("s");
        }

        controlador.processarCriarAlbum(nome, artista, musicas);
    }

    private void processarCriacaoPlaylist() {
        List<String> dadosPlaylist = mostrarCriarPlaylistAdmin();
        String nome = dadosPlaylist.get(0);
        List<Musica> musicas = new ArrayList<>();

        for (int i = 1; i < dadosPlaylist.size(); i += 2) {
            if (i + 1 >= dadosPlaylist.size()) break;
            try {
                Musica m = controlador.procurarMusica(dadosPlaylist.get(i), dadosPlaylist.get(i + 1));
                musicas.add(m);
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️ Erro ao adicionar música: " + e.getMessage());
            }
        }

        controlador.processarCriarPlaylist(nome, musicas);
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