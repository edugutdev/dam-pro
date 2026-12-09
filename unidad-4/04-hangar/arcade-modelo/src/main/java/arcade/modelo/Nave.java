package arcade.modelo;

import java.util.Objects;

/**
 * Nave del jugador en ASTRO PIXEL.
 *
 * @author edugutdev
 * @version 1.0.0
 */
public class Nave {
    /** Número máximo de vidas de cualquier nave. */
    public static final int MAX_VIDAS = 9;

    private String nombre;
    private int vidas;
    private Arma arma;   // composición: la nave TIENE UN arma

    /**
     * Crea una nave.
     *
     * @param nombre nombre de la nave; no puede quedar en blanco
     * @param vidas  vidas iniciales, entre 1 y MAX_VIDAS
     * @param arma   arma inicial; no puede ser null
     * @throws IllegalArgumentException si el nombre o las vidas no son válidos
     * @throws NullPointerException     si el arma es null
     */
    public Nave(String nombre, int vidas, Arma arma) {
        // TODO 1: si vidasValidas(vidas) es false, lanza
        //         new IllegalArgumentException("una nave necesita entre 1 y " + MAX_VIDAS + " vidas")
        this.nombre = validarNombre(nombre);
        this.vidas = vidas;
        this.arma = Objects.requireNonNull(arma, "la nave necesita un arma");
    }

    /**
     * Comprueba un número de vidas sin necesitar ninguna nave (método estático).
     *
     * @param vidas número de vidas que se quiere comprobar
     * @return true si está entre 1 y MAX_VIDAS, ambos incluidos
     */
    public static boolean vidasValidas(int vidas) {
        // TODO 2: devuelve true solo si vidas está entre 1 y MAX_VIDAS
        return true;
    }

    /**
     * Devuelve el nombre de la nave.
     *
     * @return el nombre de la nave
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la nave.
     *
     * @param nombre nuevo nombre; no puede ser null ni quedar en blanco
     * @throws IllegalArgumentException si el nombre está en blanco
     */
    public void setNombre(String nombre) {
        this.nombre = validarNombre(nombre);
    }

    /** Validación compartida por el constructor y el setter. */
    private static String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("el nombre no puede quedar en blanco");
        }
        return nombre;
    }

    /**
     * Devuelve las vidas que le quedan.
     *
     * @return las vidas que le quedan
     */
    public int getVidas() {
        return vidas;
    }

    /**
     * Devuelve el arma actual.
     *
     * @return el arma actual
     */
    public Arma getArma() {
        return arma;
    }

    /** Resta una vida. Las vidas nunca bajan de 0. */
    public void recibirImpacto() {
        // TODO 3: resta una vida, pero nunca bajes de 0
        vidas--;
    }

    /**
     * Devuelve true cuando a la nave no le quedan vidas.
     *
     * @return true cuando a la nave no le quedan vidas
     */
    public boolean isDestruida() {
        // TODO 4: devuelve true cuando no quedan vidas
        return false;
    }

    /**
     * Dispara con el arma actual.
     *
     * @return el texto del disparo, por ejemplo "Rayo dispara: LASER (10 de impacto)"
     * @throws IllegalStateException si la nave está destruida
     */
    public String disparar() {
        // TODO 5: si la nave está destruida, lanza
        //         new IllegalStateException("una nave destruida no puede disparar")
        //         Si no, devuelve nombre + " dispara: " + arma
        return "";
    }

    /**
     * Sustituye el arma actual.
     *
     * @param nueva arma nueva; no puede ser null
     * @throws NullPointerException si el arma es null
     */
    public void cambiarArma(Arma nueva) {
        this.arma = Objects.requireNonNull(nueva, "la nave necesita un arma");
    }

    /**
     * Devuelve nombre, vidas y arma, por ejemplo "Rayo | vidas: 3 | arma: LASER (10 de impacto)".
     *
     * @return nombre, vidas y arma, por ejemplo "Rayo | vidas: 3 | arma: LASER (10 de impacto)"
     */
    @Override
    public String toString() {
        // TODO 6: devuelve nombre + " | vidas: " + vidas + " | arma: " + arma
        return super.toString();
    }

    /**
     * Dos naves son iguales si tienen el mismo nombre.
     *
     * @param otro objeto con el que se compara
     * @return true si es una nave con el mismo nombre
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Nave nave)) {
            return false;
        }
        return nombre.equals(nave.nombre);
    }

    /**
     * Devuelve código hash coherente con equals.
     *
     * @return código hash coherente con equals
     */
    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
