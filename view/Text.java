package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Text {
    private static final Scanner scanner = new Scanner(System.in);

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

    public static void mostrarLoginSucesso() {
        System.out.println("✅ Login com sucesso!");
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

    public static void mostrarUtilizadorCriado() {
        System.out.println("✅ Utilizador criado com sucesso!");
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
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }

    public static String mostrarMenuUtilizador() {
        System.out.println("\n📋 Menu Utilizador:");
        System.out.println("2. Reproduzir conteúdo");
        System.out.println("3. Gerar playlist automática");
        System.out.println("4. Ver estatísticas");
        System.out.println("5. Guardar estado");
        System.out.println("6. Carregar estado");
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }

    public static List<String> mostrarReproduzirConteudo() {
        System.out.println("\n▶️ Reproduzir conteúdo");
        List<String> dados = new ArrayList<>();
        String tipo;
        do {
            System.out.print("Tipo (musica/playlist): ");
            tipo = scanner.nextLine();
            if (!validarTipoConteudo(tipo))
                System.out.println("❌ Tipo inválido. Escolha entre 'musica' ou 'playlist'.");
        } while (!validarTipoConteudo(tipo));
        dados.add(tipo);

        System.out.print("ID ou nome do conteúdo: ");
        dados.add(scanner.nextLine());

        return dados;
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

    public static void mostrarGuardarEstado() {
        System.out.println("💾 Estado guardado com sucesso!");
    }

    public static void mostrarCarregarEstado() {
        System.out.println("📂 Estado carregado com sucesso!");
    }

    public static void mostrarErroAdicionarAlbum(String mensagem) {
        System.out.println("❌ Erro ao adicionar álbum: " + mensagem);
    }

    public static void mostrarAlbumAdicionadoComSucesso() {
        System.out.println("✅ Álbum adicionado com sucesso!");
    }

    //public static List<String> mostrarAdicionarAlbumComMusicas() {
    //    System.out.println("\n💿 Adicionar novo álbum com músicas");
    //    List<String> dados = new ArrayList<>();
//
    //    System.out.print("🎵 Nome do álbum: ");
    //    dados.add(scanner.nextLine());
//
    //    System.out.print("🎤 Artista: ");
    //    dados.add(scanner.nextLine());
//
    //    int n;
    //    while (true) {
    //        System.out.print("🎶 Quantas músicas deseja adicionar? ");
    //        String input = scanner.nextLine();
    //        if (validarNumeroMusicas(input)) {
    //            n = Integer.parseInt(input);
    //            dados.add(input);
    //            break;
    //        } else {
    //            System.out.println("⚠️ Número inválido. Introduza um número inteiro positivo.");
    //        }
    //    }
//
    //    for (int i = 0; i < n; i++) {
    //        System.out.println("→ Música " + (i + 1) + ":");
//
    //        System.out.print("  Título: ");
    //        dados.add(scanner.nextLine());
//
    //        System.out.print("  Nome da editora: ");
    //        dados.add(scanner.nextLine());
//
    //        System.out.print("  Letra: ");
    //        dados.add(scanner.nextLine());
//
    //        System.out.print("  Notas musicais: ");
    //        dados.add(scanner.nextLine());
//
    //        System.out.print("  Género: ");
    //        dados.add(scanner.nextLine());
//
    //        String duracao;
    //        while (true) {
    //            System.out.print("  Duração (em segundos): ");
    //            duracao = scanner.nextLine();
    //            try {
    //                Integer.parseInt(duracao);
    //                break;
    //            } catch (NumberFormatException e) {
    //                System.out.println("⚠️ Duração inválida. Insira um número inteiro.");
    //            }
    //        }
    //        dados.add(duracao);
    //    }
//
    //    return dados;
    //}

    public static List<String> mostrarAdicionarAlbum() {
        System.out.println("\n💿 Adicionar novo álbum");
        List<String> dados = new ArrayList<>();
        System.out.print("Nome do álbum: ");
        dados.add(scanner.nextLine());
        System.out.print("Artista: ");
        dados.add(scanner.nextLine());
        return dados;
    }

    public static List<String> mostrarCriarPlaylist() {
        System.out.println("\n📻 Criar nova playlist");
        List<String> dados = new ArrayList<>();

        String email;
        do {
            System.out.print("Email do utilizador: ");
            email = scanner.nextLine();
            if (!validarEmail(email))
                System.out.println("❌ Email inválido. Por favor, introduza um email válido.");
        } while (!validarEmail(email));
        dados.add(email);

        System.out.print("Nome da playlist: ");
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

    public static boolean validarNumeroMusicas(String numeroMusicas) {
        try {
            int num = Integer.parseInt(numeroMusicas);
            return num > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
