package mision02;

/**
 * Programa de prueba de la misión 2.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio2 {


    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 02: proyecto preparado");

        Espada basica = new Espada("Espada basica", "Madera",10 );
        Espada guerrera = new Espada("Espada guerrera", "Hierro",25);
        Espada legendaria = new Espada("Espada legendaria","Diamante",50);

        basica.mostrarInformacion();
        guerrera.mostrarInformacion();
        legendaria.mostrarInformacion();

        try {
            new Espada("","Hierro",10);
        } catch (IllegalArgumentException exception) {
            System.out.println("Excepcion esperada: "+ exception.getMessage());
        }
        try {
            new Espada("Espada rota",null,10);
        } catch (IllegalArgumentException exception) {
            System.out.println("Excepcion esperada: "+exception.getMessage());
        }
        try {
            new Espada("Espeda rota", "Hierro",0);
        } catch (IllegalArgumentException exception) {
            System.out.println("Excepcion esperada: "+exception.getMessage());
        }

        System.out.println(basica);

        Espada copia = new Espada("Espada basica","Madera",10);
        System.out.println("Misma referencia: "+(basica == copia));
        System.out.println("Misma identidad; "+(basica.equals(copia)));
        System.out.println("Indentidad diferente: "+ basica.equals(null));
        System.out.println("Comparacion con null: "+basica.equals(null));
        System.out.println("Comparacion con otro tipo: "+basica.equals("texto"));
        System.out.println("Mismo hash: "+(basica.hashCode() == copia.hashCode()));/


    }
}
