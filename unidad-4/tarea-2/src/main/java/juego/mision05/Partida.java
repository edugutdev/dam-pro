package juego.mision05;

/**
 * Clase que ejecuta la partida de la mision 5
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
     * Funcion principal que recluta a los familiares y los compara
     * @param args String array de argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        Familiar cuervo = new Familiar("Luna", "cuervo");
        cuervo.mostrarFicha();
        Familiar zorro = new Familiar("Luna", "zorro");
        System.out.println("Iguales: " + cuervo.equals(zorro));
    }
}
