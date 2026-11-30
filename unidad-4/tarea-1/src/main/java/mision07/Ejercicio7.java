package mision07;

/**
 * Programa de prueba de la misión 7.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio7 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Armadura armadura = new Armadura("Alpha", 80);
        System.out.println(armadura);
        System.out.println(armadura.recibirGolpe());
        System.out.println(armadura.recibirGolpe());
        System.out.println(armadura);

        Armadura prueba = new Armadura("Prueba", 40);
        if (prueba.recibirGolpe() != 20 || prueba.recibirGolpe() != 0 || prueba.recibirGolpe() != 0) {
            System.out.println("Error: la resistencia no debe bajar de 0");
        }

        Armadura copia = new Armadura("Alpha", 80);
        Armadura otra = new Armadura("Beta", 50);
        System.out.println("Misma referencia: " + (armadura == copia));
        System.out.println("Iguales: " + armadura.equals(copia));
        System.out.println("Distintos: " + armadura.equals(otra));
        System.out.println("Null: " + armadura.equals(null));
        System.out.println("Otra clase: " + armadura.equals("texto"));
        System.out.println("Mismo hash: " + (armadura.hashCode() == copia.hashCode()));

        try {
            new Armadura("Beta", 101);
            System.out.println("Error: se ha aceptado la resistencia 101");
        } catch (IllegalArgumentException e) {
            // Comportamiento esperado
        }
        try {
            new Armadura("Beta", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Armadura("   ", 50);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

