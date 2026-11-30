package mision08;

import java.util.Objects;

/**
 * Representa un cofre que guarda monedas y solo se puede cobrar una vez.
 * @author edugutdev
 * @version 1.0.0
 */
public class Cofre {

    private final String nombre;
    private int monedas;
    private boolean abierto;


    public Cofre(String nombre, int monedas) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        if (monedas <= 0) {
            throw new IllegalArgumentException("Monedas no válido");
        }
        this.nombre = nombre.trim();
        this.monedas = monedas;
        this.abierto = false;
    }


    public int abrir() {
        if (abierto) {
            return 0;
        }
        abierto = true;
        return monedas;
    }


    public String getNombre() {
        return nombre;
    }


    public int getMonedas() {
        return monedas;
    }

    public boolean isAbierto() {
        return abierto;
    }

    @Override
    public String toString() {
        return nombre + " | monedas: " + monedas + " | abierto: " + abierto;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Cofre otro = (Cofre) obj;
        return Objects.equals(nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
