package juego.mision10;



/**
 * Clase que ejecuta la partida de la mision 10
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
     * Funcion principal que solicita retiradas con distinta antelacion
     * @param args String array de argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        LocalDateTime inicio = LocalDateTime.of(2026, 7, 2, 20, 0);
        InscripcionIncursion primera = new InscripcionIncursion("RAID-1", inicio);
        System.out.println(primera.retirarse(inicio.minusHours(23).minusMinutes(59)));
        InscripcionIncursion segunda = new InscripcionIncursion("RAID-2", inicio);
        LocalDateTime exacta = inicio.minusHours(24);
        System.out.println(segunda.retirarse(exacta));
        System.out.println(segunda.retirarse(exacta));
    }
}
