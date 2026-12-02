package juego.mision09;


/**
 * Clase que ejecuta la partida de la mision 9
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
     * Funcion principal que inscribe a Águila y muestra sus vocales y el inicio de su mes
     * @param args String array de argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        Aventurero aventurero = new Aventurero("Águila", LocalDate.of(2024, 2, 29));
        System.out.println(Alias.contarVocalesDelAlias("Águila"));
        System.out.println(aventurero.inicioMesIngreso());
    }
}
