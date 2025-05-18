package view;
import controller.ControllerStats;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import observer.ObservableM;
import observer.ObserverM;

public class StatsView implements ObserverM{
    private final ControllerStats controlador;
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Construtor da classe StatsView.
     * 
     * @param controlador Instância do controlador que gerencia a lógica.
     */
    public StatsView(ControllerStats controlador) {
        this.controlador = controlador;
        this.controlador.adicionarObserver(this);
    }

    public void correrMenu() {
        boolean sair = false;
        while (!sair) {
            String escolha = mostrarMenuEstatisticas();
            sair = controlador.escolherOpcao(escolha);
        }
    }

    /**
     * Método que exibe o menu de estatísticas e processa a escolha do utilizador.
     * 
     * @return A opção escolhida pelo utilizador.
     */
    @Override
    public void update(ObservableM source, Object dados) {
        if (dados instanceof String msg) {
            switch (msg) {
                case "VOLTAR_MENU_ADMIN" -> System.out.println("A voltar ao menu de administrador...");
                case "MUSICA_MAIS_OUVIDA" -> controlador.mostrarMusicaMaisOuvida();
                case "ARTISTA_MAIS_OUVIDO" -> controlador.mostrarArtistaMaisOuvido();
                case "UTILIZADOR_MAIS_MUSICAS_OUVIDAS" -> escolherIntervaloEExecutar();
                case "UTILIZADOR_MAIS_PONTOS" -> controlador.mostrarUtilizadorMaisPontos();
                case "GENERO_MAIS_REPRODUZIDO" -> controlador.mostrarGeneroMaisReproduzido();
                case "PLAYLISTS_PUBLICAS" -> controlador.mostrarPlaylistsPublicas();
                case "UTILIZADOR_PLAYLISTS" -> controlador.mostrarUtilizadorMaisPlaylists();
                case "OPCAO_INVALIDA_STATS" -> System.out.println("Opção inválida. Tente novamente.");
                default -> System.out.println(msg); 
            }
        }
    }

    /**
     * Método que exibe o menu de estatísticas.
     * 
     * @return A opção escolhida pelo utilizador.
     */
    public static String mostrarMenuEstatisticas() {
        System.out.println("\n📈 Estatísticas:");
        System.out.println("1. Músicas mais reproduzidas");
        System.out.println("2. Interprete mais ouvido");
        System.out.println("3. Utilizador que mais música ouviu(Sempre/Periodo de Tempo)");
        System.out.println("4. Utilizador com mais pontos");
        System.out.println("5. Tipo de música mais reproduzida");
        System.out.println("6. Número de playlists públicas");
        System.out.println("7. Utilizador com mais playlists");
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        return scanner.nextLine();
    }

    
    /**
     * Método que solicita ao utilizador um intervalo de datas e executa a ação correspondente.
     */
    public void escolherIntervaloEExecutar() {
        System.out.println("Quer analisar desde sempre ou entre duas datas? (s/d)");
        String escolha = scanner.nextLine().trim().toLowerCase();

        if (escolha.equals("s")) {
            // Desde sempre - datas null
            controlador.mostrarUtilizadorMaisMusicasOuvidas(null, null);
        } else if (escolha.equals("d")) {
            try {
                System.out.println("Insira a data inicial (yyyy-MM-dd):");
                LocalDate d1 = LocalDate.parse(scanner.nextLine().trim());

                System.out.println("Insira a data final (yyyy-MM-dd):");
                LocalDate d2 = LocalDate.parse(scanner.nextLine().trim());

                if (d2.isBefore(d1)) {
                    System.out.println("Data final não pode ser anterior à inicial.");
                    return;
                }

                controlador.mostrarUtilizadorMaisMusicasOuvidas(d1, d2);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de data inválido.");
            }
        } else {
            System.out.println("Opção inválida. Use 's' para desde sempre ou 'd' para datas.");
        }
    }
}
