package Data;

import java.io.*;

import exceptions.ErroCarregarFicheiroException;
import exceptions.ErroGuardarFicheiroException;

public class DadosData {

    /**
     * Guarda um objeto num ficheiro binário utilizando serialização.
     *
     * @param nomeFicheiro Caminho e nome do ficheiro onde o objeto será guardado.
     * @param objeto Objeto a ser serializado e guardado (deve implementar Serializable).
     * @throws ErroGuardarFicheiroException Se ocorrer um erro durante a escrita no ficheiro.
     */
    public static void guardarEmFicheiroBinario(String nomeFicheiro, Object objeto)
            throws ErroGuardarFicheiroException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeFicheiro))) {
            oos.writeObject(objeto);
        } catch (IOException e) {
            throw new ErroGuardarFicheiroException("Erro ao guardar no ficheiro: " + nomeFicheiro);
        }
    }

    /**
     * Carrega um objeto de um ficheiro binário previamente serializado.
     *
     * @param nomeFicheiro Caminho e nome do ficheiro de onde o objeto será lido.
     * @param <T> Tipo do objeto esperado após a desserialização.
     * @return Objeto lido do ficheiro e convertido para o tipo T.
     * @throws ErroCarregarFicheiroException Se o ficheiro não existir ou ocorrer erro na leitura/conversão.
     */
    public static <T> T carregarDeFicheiroBinario(String nomeFicheiro)
            throws ErroCarregarFicheiroException {
        File ficheiro = new File(nomeFicheiro);
        if (!ficheiro.exists()) {
            throw new ErroCarregarFicheiroException("Ficheiro não encontrado: " + nomeFicheiro);
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ficheiro))) {
            return (T) ois.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new ErroCarregarFicheiroException("Erro ao carregar ficheiro: " + nomeFicheiro);
        }
    }
}
