package juego.mision09;

/**
 * Clase relacionada con el alias de los aventureros
 * @author edugutdev
 * @version 1.0.0
 */
public final class Alias {

    /**
     * Constructor por defecto de la clase
     */
    private Alias() {
    }

    /**
     * Funcion que cuenta las vocales del alias, con tilde o dieresis y en mayuscula
     * @param alias String alias que se analiza
     * @return int con el numero de vocales
     * @throws IllegalArgumentException si el alias es nulo
     */
    public static int contarVocalesDelAlias(String alias) {
        if (alias == null) {
            throw new IllegalArgumentException();
        }
        String vocales = "aeiou\u00e1\u00e9\u00ed\u00f3\u00fa\u00fcAEIOU\u00c1\u00c9\u00cd\u00d3\u00da\u00dc";
        int cuenta = 0;
        for (int i = 0; i < alias.length(); i++) {
            if (vocales.indexOf(alias.charAt(i)) >= 0) {
                cuenta++;
            }
        }
        return cuenta;
    }
}
