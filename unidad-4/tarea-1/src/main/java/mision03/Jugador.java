package mision03;

import java.util.Objects;

/**
 * Representa un jugador del videojuego.
 * @author edugutdev
 * @version 1.0.0
 */
public class Jugador {

    String nombre;
    int vida;

    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre.trim();
        this.vida = 100;
    }
    public String getNombre() {
        return nombre;
    }
    public int getVida() {
        return vida;
    }
    public void recibirDanio(int cantidad) {
        vida -= cantidad;
    }
    public void curar(int cantidad) {
        vida += cantidad;
    }
    public void mostrarVida() {
        System.out.println("Vida: "+vida);
    }


    @Override
    public String toString() {
        return nombre+" | Vida: "+vida;
    }
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Jugador otro = (Jugador) object;
        return Objects.equals(nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
