package mision08;

/**
 * Programa de prueba de la misión 8.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio8 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Cofre cofre = new Cofre("Alpha", 50);
        System.out.println(cofre);
        System.out.println(cofre.abrir());
        System.out.println(cofre.abrir());
        System.out.println(cofre);

        Cofre copia = new Cofre("Alpha", 50);
        Cofre otro = new Cofre("Beta", 20);
        System.out.println("Misma referencia: " + (cofre == copia));
        System.out.println("Iguales: " + cofre.equals(copia));
        System.out.println("Distintos: " + cofre.equals(otro));
        System.out.println("Null: " + cofre.equals(null));
        System.out.println("Otra clase: " + cofre.equals("texto"));
        System.out.println("Mismo hash: " + (cofre.hashCode() == copia.hashCode()));


        try {
            new Cofre("Beta", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

