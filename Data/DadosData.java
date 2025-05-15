package Data;
import java.io.*;


import exceptions.ErroCarregarFicheiroException;
import exceptions.ErroGuardarFicheiroException;

public class DadosData {

    public static void guardarEmFicheiroBinario(String nomeFicheiro, Object objeto)
            throws ErroGuardarFicheiroException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeFicheiro))) {
            oos.writeObject(objeto);
        } catch (IOException e) {
            throw new ErroGuardarFicheiroException("Erro ao guardar no ficheiro: " + nomeFicheiro);
        }
    }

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
