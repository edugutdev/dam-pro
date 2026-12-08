package ies.puerto.es.mision6;

import java.util.Objects;
import java.util.UUID;

/**
 * @author edugutdev
 * @version 1.0.0
 */

public final class Personaje {
    private final String id;
    private final String nombre;
    private int vida;
    private final int vidaMaxima;

    public Personaje() {
        this("Personaje-" + UUID.randomUUID());
    }

    public Personaje(String id) {
        this(id, "Personaje", 100, 100);
    }

    public Personaje(String id, String nombre, int vidaMaxima) {
        this(id, nombre, vidaMaxima, vidaMaxima);
    }

    public Personaje(String id, String nombre, int vida, int vidaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida máxima debe ser positiva");
        }
        if (vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException("La vida debe estar entre 0 y la vida máxima");
        }
        this.id = id.trim();
        this.nombre = nombre.trim();
        this.vida = vida;
        this.vidaMaxima = vidaMaxima;
    }

    public void recibirDanio(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        vida -= puntos;
        if (vida < 0) {
            vida = 0;
        }
    }

    public boolean curar(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("La curación debe ser positiva");
        }
        if (vida == 0) {
            return false;
        }
        int espacioLibre = vidaMaxima - vida;
        if (puntos >= espacioLibre) {
            vida = vidaMaxima;
            return true;
        }
        vida += puntos;
        return true;
    }

    public int getVida() {
        return vida;
    }

    public boolean estaActivo() {
        return vida > 0;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Personaje that = (Personaje) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "id=" + id + " | nombre=" + nombre + " | vida=" + vida + " | vidaMaxima=" + vidaMaxima;
    }
}
