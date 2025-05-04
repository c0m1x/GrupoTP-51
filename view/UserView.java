package view;

import java.util.Scanner;

import controller.ControllerUser;
import model.Musica;
import observer.*;

import java.util.List;
import java.util.ArrayList;


public class UserView implements ObserverM {
    private static final Scanner scanner = new Scanner(System.in);
    private ControllerUser controlador;

    public UserView(ControllerUser controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this);
    }

    public void correrMenu() {
        boolean sair = false;
        while (!sair) {
            String escolha = mostrarMenuUtilizador();
            sair = controlador.escolherOpcao(escolha);
        }
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg) {
            switch (msg) {
                case "CRIAR_PLAYLIST_USER" -> {
                    List<String> dadosPlaylist = mostrarCriarPlaylistUtilizador();
                    String nome = dadosPlaylist.get(0);
                    boolean publica = dadosPlaylist.get(1).equalsIgnoreCase("s");
                    List<String> dadosMusicas = dadosPlaylist.subList(2, dadosPlaylist.size());
                    controlador.processarCriarPlaylist(nome, publica, dadosMusicas);
                }

                case "REPRODUZIR_CONTEUDO" -> {
                    List<String> dadosReproducao = mostrarReproduzirConteudo();
                    String tipo = dadosReproducao.get(0);
                    String id = dadosReproducao.get(1);
                    String modo = controlador.utilizadorEhFree()
                        ? controlador.modoReproducaoDefault()
                        : perguntarModoReproducao();

                    controlador.processarReproducao(tipo, id, modo);

                    while (true) {
                        Musica atual = controlador.getMusicaAtual();
                        if (atual == null) {
                            System.out.println("⚠️ Sem música atual.");
                            break;
                        }

                        System.out.println("\n🎶 A tocar: " + atual.getNome());
                        switch (perguntarAcaoReproducao().toLowerCase()) {
                            case "a" -> controlador.avancarMusica();
                            case "r" -> controlador.retrocederMusica();
                            case "s" -> { return; }
                            default -> System.out.println("❌ Opção inválida.");
                        }
                    }
                }

                case "ADICIONAR_PLAYLIST_BIBLIOTECA" -> {
                    String nome = mostrarAdicionarPlaylistSistema();
                    controlador.adicionarPlaylistDoSistemaAoUtilizador(nome);
                }

                case "LISTAR_PLAYLISTS_PRIVADAS" -> controlador.listarPlaylistsPrivadas();
                case "SAIR_USER" -> System.out.println("🔙 A voltar ao menu principal...");
                case "OPCAO_INVALIDA_USER" -> mostrarOpcaoInvalida();
                default -> System.out.println(msg); // mensagens de sucesso/erro
            }
        }
    }

    public static String mostrarMenuUtilizador() {
        System.out.println("\n📋 Menu Utilizador:");
        System.out.println("1. Criar playlist");
        System.out.println("2. Reproduzir conteúdo");
        System.out.println("3. Gerar playlist automática");
        System.out.println("4. Ver estatísticas");
        System.out.println("5. Listar Playlists do Utilizador");
        System.out.println("6. Adicionar Playlist à biblioteca");
        System.out.println("7. Ver pontos acumulados");
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }

    public static List<String> mostrarReproduzirConteudo() {
        List<String> dados = new ArrayList<>();
        System.out.println("\n▶️ Reproduzir conteúdo");
        System.out.println("1. Playlist");
        System.out.println("2. Música");
        System.out.println("3. Álbum");

        String tipo = "";
        while (tipo.isEmpty()) {
            switch (scanner.nextLine().trim()) {
                case "1" -> tipo = "playlist";
                case "2" -> tipo = "musica";
                case "3" -> tipo = "album";
                default -> System.out.println("❌ Opção inválida. Escolha 1, 2 ou 3.");
            }
        }

        System.out.print("Nome do conteúdo: ");
        dados.add(tipo);
        dados.add(scanner.nextLine().trim());
        return dados;
    }

    public static String mostrarGerarPlaylistAutomatica() {
        System.out.print("Email do utilizador: ");
        return scanner.nextLine();
    }

    public static String mostrarAdicionarPlaylistSistema() {
        System.out.print("Nome da playlist a adicionar: ");
        return scanner.nextLine();
    }

    public static List<String> mostrarCriarPlaylistUtilizador() {
        List<String> dados = new ArrayList<>();
        System.out.println("\n🎵 Criar nova playlist personalizada");
        System.out.print("Nome da playlist: ");
        dados.add(scanner.nextLine());

        System.out.print("A playlist será pública? (s/n): ");
        dados.add(scanner.nextLine());

        boolean adicionarMais = true;
        while (adicionarMais) {
            System.out.print("Nome do álbum da música: ");
            dados.add(scanner.nextLine());
            System.out.print("Nome da música: ");
            dados.add(scanner.nextLine());

            System.out.print("Adicionar outra música? (s/n): ");
            if (!scanner.nextLine().equalsIgnoreCase("s")) {
                adicionarMais = false;
            }
        }

        return dados;
    }

    public static void mostrarErroCriarPlaylist() {
        System.out.println("❌ A sua conta não permite criar playlists.");
    }

    public static void mostrarReproducaoNormalIniciada(String tipo, String nome) {
        System.out.println("\n▶️ Reprodução normal iniciada:");
        System.out.println("Tipo: " + tipo + " | Nome: " + nome);
    }

    public static void mostrarReproducaoAleatoriaIniciada(String tipo, String nome) {
        System.out.println("\n🔀 Reprodução aleatória iniciada:");
        System.out.println("Tipo: " + tipo + " | Nome: " + nome);
    }

    public static void mostrarErroReproduzir(String mensagem) {
        System.out.println("❌ Erro ao reproduzir: " + mensagem);
    }

    public static void mostrarOpcaoInvalida() {
        System.out.println("Opção inválida. Tente novamente.");
    }

    public static String perguntarModoReproducao() {
        System.out.println("Escolha o modo de reprodução:");
        System.out.println("1. Normal");
        System.out.println("2. Aleatório");
        while (true) {
            String opcao = scanner.nextLine().trim();
            switch (opcao) {
                case "1" -> { return "normal"; }
                case "2" -> { return "aleatorio"; }
                default -> System.out.println("❌ Opção inválida. Escolha 1 ou 2.");
            }
        }
    }
    
    public static String perguntarAcaoReproducao() {
        System.out.println("\n🎵 Ações disponíveis:");
        System.out.println("A - Avançar");
        System.out.println("R - Retroceder");
        System.out.println("S - Sair");
        System.out.print("Escolha: ");
        return scanner.nextLine().trim();
    }

}

