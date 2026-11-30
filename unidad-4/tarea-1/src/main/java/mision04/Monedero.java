package mision04;

import java.io.ObjectInputStream;
import java.util.Objects;

/**
 * Representa un monedero del videojuego.
 * @author edugutdev
 * @version 1.0.0
 */
public class Monedero {

    private String propietario;
    private int monedas;

    public Monedero(String propietario) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario no puede estar vacio");
        }
        this.propietario = propietario.trim();
        this.monedas = 100;
    }
    public void ganarMonedas(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad no valida");
            return;
        }
        monedas += cantidad;
    }
    public void gastarMonedas(int cantidad) {
        if (cantidad > monedas) {
            System.out.println("Compra rechazada");
            return;
        }
        monedas -= cantidad;
    }
    public int getMonedas() {
        return monedas;
    }
    public String getPropietario() {
        return propietario;
    }

    @Override
    public String toString() {
        return propietario+" | Monedas: "+monedas;
    }
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Monedero otro = (Monedero) object;
        return Objects.equals(propietario, otro.propietario);
    }
    @Override
    public int hashCode() {
        return Objects.hash(propietario);
    }
}


