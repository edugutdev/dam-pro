package juego.mision06;

/**
 * Clase relacionada con la bolsa de gemas
 * @author edugutdev
 * @version 1.0.0
 */
public class BolsaGemas {

    private final String propietario;
    private int capacidad;
    private int gemas;

    /**
     * Constructor de la clase
     * @param propietario String propietario de la bolsa
     * @param capacidad int capacidad maxima de la bolsa
     * @throws IllegalArgumentException si el propietario es nulo o esta en blanco o la capacidad no es positiva
     */
    public BolsaGemas(String propietario, int capacidad) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (capacidad <= 0) {
            throw new IllegalArgumentException();
        }
        this.propietario = propietario;
        this.capacidad = capacidad;
        this.gemas = 0;
    }

    /**
     * Funcion que guarda gemas en la bolsa si caben
     * @param cantidad int gemas que se quieren guardar
     * @return boolean true si se han guardado las gemas
     */
    public boolean guardar(int cantidad) {
        if (cantidad <= 0 || cantidad > capacidad - gemas) {
            return false;
        }
        gemas = gemas + cantidad;
        return true;
    }

    /**
     * Funcion que retira gemas de la bolsa si hay suficientes
     * @param cantidad int gemas que se quieren retirar
     * @return boolean true si se han retirado las gemas
     */
    public boolean retirar(int cantidad) {
        if (cantidad <= 0 || cantidad > gemas) {
            return false;
        }
        gemas = gemas - cantidad;
        return true;
    }

    @Override
    public String toString() {
        return propietario + " | capacidad: " + capacidad + " | gemas: " + gemas;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BolsaGemas otra = (BolsaGemas) obj;
        return Objects.equals(propietario, otra.propietario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(propietario);
    }
}
