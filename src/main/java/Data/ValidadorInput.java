package Data;

/**
 * Classe utilitária para validação de entradas de dados do utilizador.
 */
public class ValidadorInput {

    /**
     * Valida se uma string representa um endereço de email válido.
     *
     * @param email Endereço de email a validar.
     * @return {@code true} se o email for válido, {@code false} caso contrário.
     */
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

    /**
     * Valida se um nome é considerado válido (mínimo de 2 caracteres).
     *
     * @param nome Nome a validar.
     * @return {@code true} se o nome for válido, {@code false} caso contrário.
     */
    public static boolean validarNome(String nome) {
        return nome != null && !nome.isBlank() && nome.length() >= 2;
    }

    /**
     * Valida se uma morada é válida (não nula nem vazia).
     *
     * @param morada Morada a validar.
     * @return {@code true} se a morada for válida, {@code false} caso contrário.
     */
    public static boolean validarMorada(String morada) {
        return morada != null && !morada.isBlank();
    }

    /**
     * Valida se um plano de subscrição é válido (free, premiumBase ou premiumTop).
     *
     * @param plano Plano a validar.
     * @return {@code true} se o plano for válido, {@code false} caso contrário.
     */
    public static boolean validarPlano(String plano) {
        if (plano == null || plano.isBlank()) return false;
        String p = plano.trim().toLowerCase();
        return p.equals("free") || p.equals("premiumbase") || p.equals("premiumtop");
    }

    /**
     * Valida se o tipo de conteúdo é válido (música ou playlist).
     *
     * @param tipo Tipo de conteúdo a validar.
     * @return {@code true} se o tipo for válido, {@code false} caso contrário.
     */
    public static boolean validarTipoConteudo(String tipo) {
        if (tipo == null || tipo.isBlank()) return false;
        String t = tipo.trim().toLowerCase();
        return t.equals("musica") || t.equals("playlist");
    }
}
