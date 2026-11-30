package mision09;

/**
 * Programa de prueba de la misión 9.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio9 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Montura montura = new Montura("Alpha", 60);
        System.out.println(montura);
        System.out.println(montura.viajar());
        System.out.println(montura.viajar());
        System.out.println(montura.viajar());
        System.out.println(montura);


        Montura copia = new Montura("Alpha", 60);
        Montura otra = new Montura("Beta", 100);
        System.out.println("Misma referencia: " + (montura == copia));
        System.out.println("Iguales: " + montura.equals(copia));
        System.out.println("Distintos: " + montura.equals(otra));
        System.out.println("Null: " + montura.equals(null));
        System.out.println("Otra clase: " + montura.equals("texto"));
        System.out.println("Mismo hash: " + (montura.hashCode() == copia.hashCode()));


        // Energía 101 también debe rechazarse (se comprueba sin imprimir)
        try {
            new Montura("Beta", 101);
            System.out.println("Error: se ha aceptado la energía 101");
        } catch (IllegalArgumentException e) {
            // Comportamiento esperado
        }
        try {
            new Montura("Beta", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

