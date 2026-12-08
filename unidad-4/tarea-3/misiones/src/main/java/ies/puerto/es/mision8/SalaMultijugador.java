package ies.puerto.es.mision8;

import java.util.Objects;
import java.util.UUID;

/**
 * @author edugutdev
 * @version 1.0.0
 */
public final class SalaMultijugador {
    private final String id;
    private final String codigo;
    private boolean ocupada;

    public SalaMultijugador() {
        this("SalaMultijugador-" + UUID.randomUUID());
    }

    public SalaMultijugador(String id) {
        this(id, "ABC123", false);
    }

    public SalaMultijugador(String id, String codigo) {
        this(id, codigo, false);
    }

    public SalaMultijugador(String id, String codigo, boolean ocupada) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco");
        }
        if (!esCodigoValido(codigo)) {
            throw new IllegalArgumentException("El código debe tener 6 caracteres de A-Z o 0-9");
        }
        this.id = id.trim();
        this.codigo = codigo;
        this.ocupada = ocupada;
    }

    public static boolean esCodigoValido(String codigo) {
        if (codigo == null) {
            return false;
        }
        if (codigo.length() != 6) {
            return false;
        }
        for (int i = 0; i < codigo.length(); i++) {
            char caracter = codigo.charAt(i);
            boolean esLetra = caracter >= 'A' && caracter <= 'Z';
            boolean esDigito = caracter >= '0' && caracter <= '9';
            if (!esLetra && !esDigito) {
                return false;
            }
        }
        return true;
    }

    public boolean entrar(String intento) {
        if (intento == null || intento.isBlank()) {
            throw new IllegalArgumentException("El intento no puede ser nulo ni estar en blanco");
        }
        if (ocupada) {
            return false;
        }
        if (!codigo.equals(intento)) {
            return false;
        }
        ocupada = true;
        return true;
    }

    public boolean estaOcupada() {
        return ocupada;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        SalaMultijugador that = (SalaMultijugador) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "id=" + id + " | ocupada=" + ocupada;
    }
}
