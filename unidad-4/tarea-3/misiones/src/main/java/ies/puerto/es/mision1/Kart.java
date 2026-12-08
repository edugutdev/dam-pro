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
     * Constructor por defecto
     */
    public Kart() {
        this("KART-" + UUID.randomUUID(), "Kart básico", 0, 80);
    }

    /**
     * Constructor con el identificador del kart
     * @param sId String Identificador unico del kart
     */
    public Kart(String sId) {
        this(sId,"Kart básico",0, 80);
    }

    /**
     * Constructor con todas las propiedades de kart
     * @param id String Identificador del kart
     * @param nombre String con el nombre del kart
     * @param velocidadMaxima int velocidad maxima del kart
     */
    public Kart(String id, String nombre, int velocidadMaxima) {
        this(id,nombre,0,velocidadMaxima);
    }

    /**
     * Constructor que crea el kar con todas sus propiedades
     * @param sId String Identificador del kart
     * @param sNombre String con el nombre del kart
     * @param iVelocidad int velocidad del kart
     * @param iVelocidadMaxima int velocidad maxima del kart
     */
    public Kart(String sId, String sNombre, int iVelocidad, int iVelocidadMaxima) {
        if (sId == null || sId.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo");
        }
        this.id = sId.trim();
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        this.nombre = sNombre.trim();
        if (iVelocidadMaxima <= 0) {
            throw new IllegalArgumentException("La velocidad no puede ser negativa");
        }
        this.velocidadMaxima = iVelocidadMaxima;
        if (iVelocidad < 0 || iVelocidad > this.velocidadMaxima) {
            throw new IllegalArgumentException("La velocidad no puede ser negativa o mayor a la maxima");
        }
        this.velocidad = iVelocidad;
    }

    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException("El incremento debe ser positivo");
        }
        velocidad += incremento;
        if (velocidad > velocidadMaxima) {
            velocidad = velocidadMaxima;
        }
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Kart that = (Kart) object;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " | nombre: " + nombre + " | velocidadMaxima=" + velocidadMaxima + " | velocidad=" + velocidad;
    }
}
