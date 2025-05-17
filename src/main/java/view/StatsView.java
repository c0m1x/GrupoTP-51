package view;
import controller.ControllerStats;
import java.util.*;
import observer.ObservableM;
import observer.ObserverM;

public class StatsView implements ObserverM{
    private final ControllerStats controlador;
    private static final Scanner scanner = new Scanner(System.in);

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

    @Override
public void update(ObservableM source, Object dados) {
    if (dados instanceof String msg) {
        switch (msg) {
            case "VOLTAR_MENU_ADMIN" -> System.out.println("A voltar ao menu de administrador...");
            case "MUSICA_MAIS_OUVIDA" -> controlador.mostrarMusicaMaisOuvida();
            case "ARTISTA_MAIS_OUVIDO" -> controlador.mostrarArtistaMaisOuvido();
            case "UTILIZADOR_MAIS_MUSICAS_OUVIDAS" -> controlador.mostrarUtilizadorMaisMusicasOuvidas(null,null);
            case "UTILIZADOR_MAIS_PONTOS" -> controlador.mostrarUtilizadorMaisPontos();
            case "GENERO_MAIS_REPRODUZIDO" -> controlador.mostrarGeneroMaisReproduzido();
            case "PLAYLISTS_PUBLICAS" -> controlador.mostrarPlaylistsPublicas();
            case "UTILIZADOR_PLAYLISTS" -> controlador.mostrarUtilizadorMaisPlaylists();
            case "OPCAO_INVALIDA_STATS" -> System.out.println("Opção inválida. Tente novamente.");
            default -> System.out.println(msg); 
        }
    }
}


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
}
