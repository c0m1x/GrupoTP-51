package view;
import controller.Controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import observer.*;

public class Text implements ObserverM{
    private static final Scanner scanner = new Scanner(System.in);

    private Controller controlador;

    public Text(Controller controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this); // Observa o controlador
    }

    public void correrMenu() {
        controlador.menuCorre();
    }

    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String mensagem) {
            System.out.println(mensagem);
        }
    }

    public static String mostrarMenuInicial() {
        System.out.println("\n🎵 Bem-vindo ao SpotifUM 🎵");
        System.out.println("1. Criar novo utilizador");
        System.out.println("2. Login como utilizador");
        System.out.println("3. Modo administrador");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }

    public static String mostrarEmailLogin() {
        String email;
        do {
            System.out.print("Email: ");
            email = scanner.nextLine();
            if (!validarEmail(email))
                System.out.println("❌ Email inválido. Por favor, introduza um email válido.");
        } while (!validarEmail(email));
        return email;
    }

    public static void mostrarErroLogin(String erro) {
        System.out.println("❌ " + erro);
    }

    public static void mostrarSair() {
        System.out.println("A sair... Até à próxima! 👋");
    }

    public static void mostrarOpcaoInvalida() {
        System.out.println("Opção inválida. Tente novamente.");
    }

    public static List<String> mostrarCriarUtilizador() {
        System.out.println("\n👤 Criar novo utilizador");
        List<String> dados = new ArrayList<>();

        String nome;
        do {
            System.out.print("Nome: ");
            nome = scanner.nextLine();
            if (!validarNome(nome))
                System.out.println("❌ Nome inválido. Deve ter pelo menos 2 caracteres.");
        } while (!validarNome(nome));
        dados.add(nome);

        String email;
        do {
            System.out.print("Email: ");
            email = scanner.nextLine();
            if (!validarEmail(email))
                System.out.println("❌ Email inválido. Por favor, introduza um email válido.");
        } while (!validarEmail(email));
        dados.add(email);

        String morada;
        do {
            System.out.print("Morada: ");
            morada = scanner.nextLine();
            if (!validarMorada(morada))
                System.out.println("❌ Morada inválida. Por favor, introduza uma morada válida.");
        } while (!validarMorada(morada));
        dados.add(morada);

        String plano;
        do {
            System.out.print("Plano (Free, PremiumBase, PremiumTop): ");
            plano = scanner.nextLine();
            if (!validarPlano(plano)) {
                mostrarPlanoInvalido();
                plano = "Free";
                break;
            }
        } while (!validarPlano(plano));
        dados.add(plano);

        return dados;
    }

    public static void mostrarPlanoInvalido() {
        System.out.println("⚠️ Plano inválido, a definir como FREE por defeito.");
    }

    public static void mostrarErroUtilizador(String erro) {
        System.out.println("❌ Erro: " + erro);
    }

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

    public static String mostrarMenuUtilizador() {
        System.out.println("\n📋 Menu Utilizador:");
        System.out.println("1. Criar playlist");
        System.out.println("2. Reproduzir conteúdo");
        System.out.println("3. Gerar playlist automática");
        System.out.println("4. Ver estatísticas");
        System.out.println("5. Listar Playlists do Utilizador");
        System.out.println("6. Adicionar Playlist à biblioteca");
        System.out.println("7. Ver pontos acumulados"); // <--- nova opção
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }
    

    public static List<String> mostrarReproduzirConteudo() {
        System.out.println("\n▶️ Reproduzir conteúdo");
        System.out.println("Escolha o tipo de conteúdo:");
        System.out.println("1. Playlist");
        System.out.println("2. Música");
        System.out.println("3. Álbum");
    
        String tipo = "";
        while (tipo.isEmpty()) {
            switch (scanner.nextLine().trim()) {
                case "1" -> tipo = "playlist";
                case "2" -> tipo = "musica";
                case "3" -> tipo = "album";
                default -> System.out.println("❌ Opção inválida. Por favor, escolha 1, 2 ou 3.");
            }
        }
    
        System.out.print("Nome do conteúdo: ");
        String nome = scanner.nextLine().trim();
    
        return List.of(tipo, nome);
    }
    

    public static String mostrarGerarPlaylistAutomatica() {
        System.out.println("\n⚙️ Gerar playlist automática");

        String email;
        do {
            System.out.print("Email do utilizador: ");
            email = scanner.nextLine();
            if (!validarEmail(email))
                System.out.println("❌ Email inválido. Por favor, introduza um email válido.");
        } while (!validarEmail(email));

        return email;
    }

    public static void mostrarMenuEstatisticas() {
        System.out.println("\n📊 Estatísticas disponíveis:");
        System.out.println("1. Música mais reproduzida");
        System.out.println("2. Intérprete mais escutado");
        System.out.println("3. Utilizador mais ativo");
        System.out.println("4. Utilizador com mais pontos");
        System.out.println("5. Género musical mais popular");
        System.out.println("6. Nº de playlists públicas");
        System.out.println("7. Utilizador com mais playlists");
        System.out.print("Escolha uma opção: ");
    }


    //ALBUNS
    
    public static void mostrarErroAdicionarAlbum(String mensagem) {
        System.out.println("❌ Erro ao adicionar álbum: " + mensagem);
    }

    public static List<String> mostrarAdicionarAlbum() {
        System.out.println("\n💿 Adicionar novo álbum");
        List<String> dados = new ArrayList<>();
        System.out.print("Nome do álbum: ");
        dados.add(scanner.nextLine());
        System.out.print("Artista: ");
        dados.add(scanner.nextLine());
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
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
    
    public static String perguntarUrlMusica() {
        System.out.print("Insira o URL do vídeo: ");
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
    
    

    //PLAYLISTS

    public static void mostrarErroAdicionarPlaylist(String mensagem) {
        System.out.println("❌ Erro ao adicionar playlist: " + mensagem);
    }

    public static List<String> mostrarCriarPlaylistAdmin() {
        System.out.println("\n📻 Criar nova playlist");
        List<String> dados = new ArrayList<>();
    
        System.out.print("Nome da playlist: ");
        dados.add(scanner.nextLine());
    
        boolean adicionarMais = true;
        while (adicionarMais) {
            System.out.print("Nome do álbum da música: ");
            String album = scanner.nextLine();
            dados.add(album);
    
            System.out.print("Nome da música a adicionar: ");
            String musica = scanner.nextLine();
            dados.add(musica);
    
            String resposta = perguntarSeAdicionaMaisMusica();
            if (!resposta.equalsIgnoreCase("s")) {
                adicionarMais = false;
            }
        }
    
        return dados;
    }

    public static String mostrarAdicionarPlaylistSistema() {
        System.out.println("\n📥 Adicionar playlist à biblioteca");
        System.out.print("Nome da playlist a adicionar: ");
        return scanner.nextLine();
    }
    
    
    public static List<String> mostrarCriarPlaylistUtilizador() {
        System.out.println("\n🎵 Criar nova playlist personalizada");
        List<String> dados = new ArrayList<>();
        
        System.out.print("Nome da playlist: ");
        dados.add(scanner.nextLine());

        System.out.print("A playlist será pública? (s/n): ");
        dados.add(scanner.nextLine());
        
        boolean adicionarMais = true;
        while (adicionarMais) {
            System.out.print("Nome do álbum da música: ");
            String album = scanner.nextLine();
            dados.add(album);
        
            System.out.print("Nome da música a adicionar: ");
            String musica = scanner.nextLine();
            dados.add(musica);
        
            String resposta = perguntarSeAdicionaMaisMusica();
            if (!resposta.equalsIgnoreCase("s")) {
                adicionarMais = false;
            }
        }
        
        return dados;
    }

    public static void mostrarErroCriarPlaylist() {
        System.out.println("❌ A sua conta não permite criar playlists.");
    }

public static void mostrarErroReproduzir(String mensagem) {
    System.out.println("❌ Erro ao reproduzir conteúdo: " + mensagem);
}

public static void mostrarReproducaoNormalIniciada(String tipo, String nome) {
    System.out.println("\n▶️ Reprodução normal iniciada:");
    System.out.println("Tipo: " + tipo);
    System.out.println("Nome: " + nome);
    
    switch (tipo.toLowerCase()) {
        case "album" -> System.out.println("Reproduzindo músicas do álbum em ordem original...");
        case "playlist" -> System.out.println("Reproduzindo músicas da playlist em ordem original...");
        case "musica" -> System.out.println("Reproduzindo música: " + nome);
    }
}

public static void mostrarReproducaoAleatoriaIniciada(String tipo, String nome) {
    System.out.println("\n🔀 Reprodução aleatória iniciada:");
    System.out.println("Tipo: " + tipo);
    System.out.println("Nome: " + nome);
    
    switch (tipo.toLowerCase()) {
        case "album" -> System.out.println("Reproduzindo músicas do álbum em ordem aleatória...");
        case "playlist" -> System.out.println("Reproduzindo músicas da playlist em ordem aleatória...");
        case "musica" -> System.out.println("Reproduzindo música: " + nome);
    }
}

public static void mostrarLetraDaMusica(String letra) {
    System.out.println("\n📝 Letra da música:");
    System.out.println("----------");
    System.out.println(letra);
    System.out.println("----------");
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

public static void mostrarModoReproducao(String tipo, String nome, String modo) {
    if (modo.equalsIgnoreCase("aleatorio")) {
        mostrarReproducaoAleatoriaIniciada(tipo, nome);
    } else {
        mostrarReproducaoNormalIniciada(tipo, nome);
    }
}

    

    /////////// Funções de validação //////////

    public static boolean validarEmail(String email) {
        if (email == null || email.isBlank()) return false;
        String[] partes = email.split("@");
        if (partes.length != 2) return false;
        String antesDoArroba = partes[0];
        String depoisDoArroba = partes[1];
        if (antesDoArroba.isBlank() || depoisDoArroba.isBlank()) return false;
        if (!depoisDoArroba.contains(".")) return false;
        for (String parte : depoisDoArroba.split("\\.")) {
            if (parte.isBlank()) return false;
        }
        return true;
    }

    public static boolean validarNome(String nome) {
        return nome != null && !nome.isBlank() && nome.length() >= 2;
    }

    public static boolean validarMorada(String morada) {
        return morada != null && !morada.isBlank();
    }

    public static boolean validarPlano(String plano) {
        if (plano == null || plano.isBlank()) return false;
        String p = plano.trim().toLowerCase();
        return p.equals("free") || p.equals("premiumbase") || p.equals("premiumtop");
    }

    public static boolean validarTipoConteudo(String tipo) {
        if (tipo == null || tipo.isBlank()) return false;
        String t = tipo.trim().toLowerCase();
        return t.equals("musica") || t.equals("playlist");
    }

}
