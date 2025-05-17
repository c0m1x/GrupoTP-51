package Data;

public class ValidadorInput {
    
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

