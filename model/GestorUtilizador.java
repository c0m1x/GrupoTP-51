import java.io.*;
import java.util.*;

public class GestorUtilizador {
    private Map<String, Utilizador> utilizadores;

    public GestorUtilizador() {
        this.utilizadores = new HashMap<>();
        carregarDeFicheiroBinario("utilizadores.bin");
    }

    public GestorUtilizador(Map<String, Utilizador> utilizadores) {
        this.utilizadores = utilizadores;
    }

    public GestorUtilizador(GestorUtilizador umGestor) {
        this.utilizadores = umGestor.getGestorUtilizador();
    }

    public Map<String, Utilizador> getGestorUtilizador() {
        Map<String, Utilizador> res = new HashMap<>();
        for (Map.Entry<String, Utilizador> entry : this.utilizadores.entrySet()) {
            res.put(entry.getKey(), entry.getValue().clone());
        }
        return res;
    }

    public void setGestorUtilizador(Map<String, Utilizador> gestorUtilizador) {
        this.utilizadores = new HashMap<>();
        for (Map.Entry<String, Utilizador> entry : gestorUtilizador.entrySet()) {
            this.utilizadores.put(entry.getKey(), entry.getValue().clone());
        }
    }
    
    public static boolean validarEmail(String email) {
        if (email == null || email.isBlank()) return false;
    
        String[] partes = email.split("@");
        if (partes.length != 2) return false;
    
        String antesDoArroba = partes[0];
        String depoisDoArroba = partes[1];
    
        if (antesDoArroba.isBlank() || depoisDoArroba.isBlank()) return false;
        if (!depoisDoArroba.contains(".")) return false;
    
        String[] dominioPartes = depoisDoArroba.split("\\.");
        if (dominioPartes.length < 2) return false;
    
        for (String parte : dominioPartes) {
            if (parte.isBlank()) return false;
        }
    
        return true;
    }

    public void adicionarUtilizador(Utilizador u) {
        String email = u.getEmail();
        if (!validarEmail(email)) {
            throw new IllegalArgumentException("❌ Email inválido. Tente novamente.");
        }
        if (this.utilizadores.containsKey(email)) {
            throw new IllegalArgumentException("Já existe um utilizador com esse email.");
        }
        this.utilizadores.put(email, u.clone());
    }

    public void guardarEmFicheiroBinario(String nomeFicheiro) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeFicheiro))) {
            oos.writeObject(this.utilizadores);
            System.out.println("✅ Utilizadores guardados com sucesso em " + nomeFicheiro);
        } catch (IOException e) {
            System.out.println("❌ Erro ao guardar utilizadores: " + e.getMessage());
        }
    }

    public void carregarDeFicheiroBinario(String nomeFicheiro) {
        File ficheiro = new File(nomeFicheiro);
        if (!ficheiro.exists()) {
            System.out.println("ℹ️ Ficheiro de utilizadores não encontrado. A iniciar com base vazia.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeFicheiro))) {
            Object obj = ois.readObject();
            if (obj instanceof Map<?, ?> map) {
                this.utilizadores = new HashMap<>();
                for (Map.Entry<?, ?> entry : map.entrySet()) {
                    if (entry.getKey() instanceof String chave && entry.getValue() instanceof Utilizador valor) {
                        this.utilizadores.put(chave, valor.clone());
                    }
                }
                System.out.println("📂 Utilizadores carregados com sucesso de " + nomeFicheiro);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("❌ Erro ao carregar utilizadores: " + e.getMessage());
        }
    }

    public void listarUtilizadores() {
        if (utilizadores.isEmpty()) {
            System.out.println("ℹ️ Nenhum utilizador registado.");
            return;
        }
    
        System.out.println("\n📋 Lista de utilizadores registados:");
        for (Utilizador u : utilizadores.values()) {
            System.out.println("- " + u.getNome() + " | " + u.getEmail());
        }
    }
    
}