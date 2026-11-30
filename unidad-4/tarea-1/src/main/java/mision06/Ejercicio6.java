package mision06;

/**
 * Programa de prueba de la misión 6.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio6 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Pocion pocion = new Pocion("Alpha", 3);
        System.out.println(pocion);
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion);


        Pocion copia = new Pocion("Alpha", 3);
        Pocion otra = new Pocion("Beta", 2);
        System.out.println("Misma referencia: " + (pocion == copia));
        System.out.println("Iguales: " + pocion.equals(copia));
        System.out.println("Distintos: " + pocion.equals(otra));
        System.out.println("Null: " + pocion.equals(null));
        System.out.println("Otra clase: " + pocion.equals("texto"));
        System.out.println("Mismo hash: " + (pocion.hashCode() == copia.hashCode()));


        // Dosis 6 también debe rechazarse (se comprueba sin imprimir para respetar la salida esperada)
        try {
            new Pocion("Beta", 6);
            System.out.println("Error: se ha aceptado la dosis 6");
        } catch (IllegalArgumentException e) {
            // Comportamiento esperado
        }
        try {
            new Pocion("Beta", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Pocion("   ", 3);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

