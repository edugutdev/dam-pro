package mision06;

import java.util.Objects;

/**
 * Representa una poción de curación con dosis limitadas.
 * @author edugutdev
 * @version 1.0.0
 */
public class Pocion {

    private final String nombre;
    private int dosis;


    public Pocion(String nombre, int dosis) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        if (dosis < 1 || dosis > 5) {
            throw new IllegalArgumentException("Dosis no válido");
        }
        this.nombre = nombre.trim();
        this.dosis = dosis;
    }

    public int beber() {
        if (dosis == 0) {
            return 0;
        }
        dosis--;
        return 25;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDosis() {
        return dosis;
    }


    @Override
    public String toString() {
        return nombre + " | dosis: " + dosis;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pocion otra = (Pocion) obj;
        return Objects.equals(nombre, otra.nombre);
    }


    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
