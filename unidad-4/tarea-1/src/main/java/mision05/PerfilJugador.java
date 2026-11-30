package mision05;

import java.util.Objects;

/**
 * Representa el perfil de progreso de un jugador.
 * @author edugutdev
 * @version 1.0.0
 */
public class PerfilJugador {
    private String nombre;
    private int nivel;
    private int experiencia;


    public PerfilJugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
        this.nivel = 1;
        this.experiencia = 0;
    }



    public void ganarExperiencia(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("XP no válida");
            return;
        }
        experiencia += cantidad;
    }

    public void subirNivel() {
        if (experiencia < 100) {
            System.out.println("No se puede subir de nivel");
            return;
        }
        experiencia -= 100;
        nivel++;
        System.out.println("¡Has subido de nivel!");
    }

    public void mostrarPerfil() {
        System.out.println(this);
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }


    @Override
    public String toString() {
        return nombre + " | Nivel: " + nivel + " | XP: " + experiencia;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PerfilJugador otro = (PerfilJugador) obj;
        return Objects.equals(nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}


