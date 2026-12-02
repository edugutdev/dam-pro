package juego.mision05;

/**
 * Clase relacionada con el familiar del aventurero
 * @author edugutdev
 * @version 1.0.0
 */
public class Familiar {
    /** Nombre del familiar, identifica al objeto */
    private final String nombre;
    /** Especie a la que pertenece el familiar */
    private String especie;

    /**
     * Constructor de la clase
     * @param nombre String nombre del familiar
     * @param especie String especie del familiar
     * @throws IllegalArgumentException si el nombre o la especie son nulos o estan en blanco
     */
    public Familiar(String nombre, String especie) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        this.especie = especie;
    }

    public void mostrarFicha() {
        System.out.println(this);
    }

 
    @Override
    public String toString() {
        return nombre + " | especie: " + especie;
    }

 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Familiar otro = (Familiar) obj;
        return Objects.equals(nombre, otro.nombre);
    }


    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
