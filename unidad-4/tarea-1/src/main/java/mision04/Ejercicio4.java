package mision04;

/**
 * Programa de prueba de la misión 4.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio4 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 04: proyecto preparado");
        Monedero monedero = new Monedero("Shadow");
        System.out.println("Inicial: "+monedero.getMonedas());
        monedero.ganarMonedas(50);
        System.out.println("Tras ganar: "+monedero.getMonedas());
        monedero.gastarMonedas(80);
        System.out.println("Tras comprar: "+monedero.getMonedas());
        monedero.gastarMonedas(200);
        monedero.ganarMonedas(-50);
        System.out.println("Final: "+monedero.getMonedas());

        try {
            new Monedero(null);
        } catch (IllegalArgumentException exception) {
            System.out.println("Excepcion  esperada: "+exception.getMessage());
        }



        System.out.println(monedero);

        Monedero copia = new Monedero("Shadow");
        Monedero otro = new Monedero("Ghost");
        System.out.println("Misma referencia: "+(monedero == copia));
        System.out.println("Misma identidad: "+monedero.equals(copia));
        System.out.println("Identidad diferente: "+monedero.equals(otro));
        System.out.println("Comparacion con null: "+monedero.equals("texto"));
        System.out.println("Comparacion con otro tipo: "+(monedero.hashCode() == copia.hashCode()));

    }
}
