package juego.mision07;

/**
 * Clase que ejecuta la partida de la mision 7
 * @author edugutdev
 * @version 1.0.0
 */
public final class Partida {

    /**
     * Constructor por defecto de la clase
     */
    private Partida() {
    }

    /**
     * Funcion principal que bloquea y recarga el escudo de Égida
     * @param args String array de argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        EscudoRunico escudo = new EscudoRunico("Égida", 25);
        System.out.println(escudo.bloquear());
        System.out.println(escudo.bloquear());
        System.out.println(escudo.recargar());
        System.out.println(escudo.recargar());
        System.out.println(escudo.recargar());
    }
}
