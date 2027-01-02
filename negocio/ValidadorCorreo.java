package negocio;

/**
 * Reúne la regla de formato de correo que comparten los gestores.
 */
public class ValidadorCorreo {
    private static final String FORMATO =
            "[A-Za-z0-9_%+-]+(\\.[A-Za-z0-9_%+-]+)*"
            + "@([A-Za-z0-9]([A-Za-z0-9-]*[A-Za-z0-9])?\\.)+[A-Za-z]{2,}";

    /**
     * Comprueba si un correo tiene el formato usuario@dominio.extension.
     *
     * @param correo correo que se desea comprobar
     * @return true si el formato es válido y false en caso contrario
     */
    public static boolean esValido(String correo) {
        return correo != null && correo.matches(FORMATO);
    }
}
