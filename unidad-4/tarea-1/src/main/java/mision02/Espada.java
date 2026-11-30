package mision02;

import java.util.Objects;

/**
 * Representa una espada del videojuego.
 * @author edugutdev
 * @version 1.0.0
 */
public class Espada {

    String nombre;
    String material;
    int danio;

    public Espada(String nombre, String material, int danio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("El material no puede estar vacio");
        }
        if (danio <= 0) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        this.nombre = nombre.trim();
        this.material = material.trim();
        this.danio = danio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMaterial() {
        return material;
    }

    public int getDanio() {
        return danio;
    }

    public void mostrarInformacion() {
        System.out.println(nombre+" - "+material+" - "+danio+" de daño");
    }

    @Override
    public String toString() {
        return nombre+" - "+material+" - "+danio+" de daño";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Espada otra = (Espada) object;
        return Objects.equals(nombre, otra.nombre);



    }
    @Override
    public int hashCode () {
        return Objects.hash(nombre);
    }

}
