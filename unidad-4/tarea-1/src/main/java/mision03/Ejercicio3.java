package mision03;

/**
 * Programa de prueba de la misión 3.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio3 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 03: proyecto preparado");

        Jugador jugador = new Jugador("Sahdow");
        jugador.mostrarVida();
        jugador.recibirDanio(30);
        jugador.mostrarVida();
        jugador.recibirDanio(20);
        jugador.mostrarVida();
        jugador.curar(25);
        jugador.mostrarVida();

        try {
            new Jugador(null);
        } catch (IllegalArgumentException exception) {
            System.out.println("Excepcion esperada: "+exception.getMessage());
        }

        System.out.println(jugador);

        Jugador copia = new Jugador("Shadow");
        Jugador otro = new Jugador("Ghost");
        System.out.println("Misma referencia: "+(jugador == copia));
        System.out.println("Misma identidad: "+jugador.equals(copia));
        System.out.println("Identidad diferente: "+jugador.equals(otro));
        System.out.println("Comparacion con null: "+jugador.equals(null));
        System.out.println("Comparacion con otro tipo: "+jugador.equals("texto"));
        System.out.println("Mismo hash: "+(jugador.hashCode() == copia.hashCode()));
    }
}
