package mision05;



/**
 * Programa de prueba de la misión 5.
 * @author edugutdev
 * @version 1.0.0
 */
public class Ejercicio5 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        PerfilJugador perfil = new PerfilJugador("Shadow");
        perfil.mostrarPerfil();
        perfil.subirNivel();
        perfil.ganarExperiencia(40);
        perfil.ganarExperiencia(60);
        perfil.subirNivel();
        perfil.ganarExperiencia(-10);
        perfil.mostrarPerfil();


        try {
            new PerfilJugador(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }

        System.out.println(perfil);

        PerfilJugador copia = new PerfilJugador("Shadow");
        PerfilJugador otro = new PerfilJugador("Ghost");
        System.out.println("Misma referencia: " + (perfil == copia));
        System.out.println("Misma identidad: " + perfil.equals(copia));
        System.out.println("Identidad diferente: " + perfil.equals(otro));
        System.out.println("Comparación con null: " + perfil.equals(null));
        System.out.println("Comparación con otro tipo: " + perfil.equals("texto"));
        System.out.println("Mismo hash: " + (perfil.hashCode() == copia.hashCode()));
    }
}

