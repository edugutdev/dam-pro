package juego.mision06;

/**
 * Clase que ejecuta la partida de la mision 6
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
     * Funcion principal que guarda y retira gemas de la bolsa de Luna
     * @param args String array de argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);
        System.out.println(bolsa.guardar(8));
        System.out.println(bolsa.guardar(3));
        System.out.println(bolsa.retirar(8));
        System.out.println(bolsa);
    }
}
