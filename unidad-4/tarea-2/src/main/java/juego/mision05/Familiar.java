package juego.mision05;

/**
 * Representa un familiar que acompaña al aventurero y se identifica por su nombre.
 * @author edugutdev
 * @version 1.0.0
 */
public class Familiar {

    private final String nombre;
    private String especie;

    /**
     * Crea un familiar validando que ambos textos sean obligatorios.
     * @param nombre nombre del familiar, no nulo ni en blanco
     * @param especie especie del familiar, no nula ni en blanco
     * @throws IllegalArgumentException si el nombre o la especie son nulos, vacíos o están en blanco
     */
    public Familiar(String nombre, String especie) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("La especie es obligatoria");
        }
        this.nombre = nombre;
        this.especie = especie;
    }


    public String getNombre() {
        return nombre;
    }


    public String getEspecie() {
        return especie;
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
