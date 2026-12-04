package ies.puerto.es.mision1;

/**
 * @author edugutdev
 * @version 1.0.0
 */
public final class Kart {
    private final String id;
    private final String nombre;
    private int velocidad;
    private final int velocidadMaxima;

    /**
     *Constructor por defecto
     */
    public Kart() {
        id = "";
        nombre = "Kart basico";
        velocidadMaxima = 80;
        this.velocidad = 0;
    }

    /**
     * Constructor con el identificador del kart
     * @param sId String identificador unico del kart
     */
    public Kart(String sId) {
        if (sId == null | sId.isBlank()){
            throw new IllegalArgumentException("El ID no puede ser nulo ni vacio.");
        }
        this.id = sId;
        nombre = "Kart basico";
        velocidadMaxima = 80;
        this.velocidad = 0;
    }

    /**
     * Constructor con todas las propiedades
     * @param id String identificador del kart
     * @param nombre String nombre del kart
     * @param velocidadMaxima Int velocidad maxima del kart
     */
    public Kart(String id, String nombre, int velocidadMaxima) {

        this.id = id;
        this.nombre = nombre;
        this.velocidadMaxima = velocidadMaxima;
        this.velocidad = 0;

    }

    /**
     * Constructor que crea el kart con tddas las propieddes
     * @param sId String identificador del kart
     * @param sNombre String nombre del kart
     * @param iVelocidad int velocidad del kart
     * @param iVelocidadMaxima int velocidad maxxima del kart
     */
    public Kart(String sId, String sNombre, int iVelocidad, int iVelocidadMaxima) {
        if (sId == null || sId.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = sId.trim().toUpperCase();
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = sNombre;
        if (iVelocidadMaxima < 0) {
            throw new IllegalArgumentException();
        }
        this.velocidadMaxima = iVelocidadMaxima;
        if (iVelocidad < 0 || iVelocidad > this.velocidadMaxima) {
            throw new IllegalArgumentException();
        }
        this.velocidad = iVelocidad;
    }

    public void acelerar(int incremento) {
// TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public boolean equals(Object otro) {
// TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }

    @Override
    public int hashCode() {
// TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }

    @Override
    public String toString() {
// TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }
}