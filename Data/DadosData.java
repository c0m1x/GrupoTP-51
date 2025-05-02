package Data;
import java.io.*;
import java.util.Optional;

public class DadosData {

    /**
     * Guarda um objeto num ficheiro binário.
     * @param nomeFicheiro Nome do ficheiro a guardar.
     * @param objeto Objeto a serializar (tem de implementar Serializable).
     * @return true se o objeto foi guardado com sucesso, false caso contrário.
     */
    public static boolean guardarEmFicheiroBinario(String nomeFicheiro, Object objeto) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeFicheiro))) {
            oos.writeObject(objeto);
            System.out.println("✅ Dados guardados com sucesso em " + nomeFicheiro);
            return true;
        } catch (IOException e) {
            System.out.println("❌ Erro ao guardar dados: " + e.getMessage());
            return false;
        }
    }

    /**
     * Carrega um objeto de um ficheiro binário.
     * @param nomeFicheiro Nome do ficheiro a carregar.
     * @param <T> Tipo esperado do objeto.
     * @return Optional com o objeto carregado, ou vazio se falhar.
     */
    @SuppressWarnings("unchecked")
    public static <T> Optional<T> carregarDeFicheiroBinario(String nomeFicheiro) {
        File ficheiro = new File(nomeFicheiro);
        if (!ficheiro.exists()) {
            System.out.println("ℹ️ Ficheiro " + nomeFicheiro + " não encontrado.");
            return Optional.empty();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeFicheiro))) {
            Object obj = ois.readObject();
            System.out.println("✅ Ficheiro carregado com sucesso: " + nomeFicheiro); // Mensagem de sucesso
            return Optional.of((T) obj);
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("❌ Erro ao carregar dados: " + e.getMessage());
            return Optional.empty();
        }
    }
}
