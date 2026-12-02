package juego.mision08;

/**
 * Clase que ejecuta la partida de la mision 8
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
     * Funcion principal que abre el cofre LUX y lo compara con otro sellado
     * @param args String array de argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        CofreJefe cofre = new CofreJefe("LUX", 75);
        System.out.println(cofre.abrir());
        System.out.println(cofre.abrir());
        System.out.println(cofre.abrir());
        CofreJefe sellado = new CofreJefe("LUX", 75);
        System.out.println("Iguales: " + cofre.equals(sellado));
    }
}
