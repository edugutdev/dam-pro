package juego.mision08;

/**
 * Clase relacionada con el cofre del jefe
 * @author edugutdev
 * @version 1.0.0
 */
public class CofreJefe {

    private final String runa;
    private int recompensa;
    private boolean abierto;

    /**
     * Constructor de la clase
     * @param runa String runa que identifica el cofre
     * @param recompensa int recompensa guardada en el cofre
     * @throws IllegalArgumentException si la runa es nula o esta en blanco o la recompensa no es positiva
     */
    public CofreJefe(String runa, int recompensa) {
        if (runa == null || runa.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (recompensa <= 0) {
            throw new IllegalArgumentException();
        }
        this.runa = runa;
        this.recompensa = recompensa;
        this.abierto = false;
    }

    /**
     * Funcion que abre el cofre y entrega la recompensa solo la primera vez
     * @return int con la recompensa o cero si ya estaba abierto
     */
    public int abrir() {
        if (abierto) {
            return 0;
        }
        abierto = true;
        return recompensa;
    }

    @Override
    public String toString() {
        return runa + " | recompensa: " + recompensa + " | abierto: " + abierto;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CofreJefe otro = (CofreJefe) obj;
        return Objects.equals(runa, otro.runa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(runa);
    }
}
