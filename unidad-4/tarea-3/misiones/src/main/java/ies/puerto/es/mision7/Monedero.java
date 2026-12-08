package ies.puerto.es.mision7;

import java.util.Objects;
import java.util.UUID;

/**
 * @author edugutdev
 * @version 1.0.0
 */

public final class Monedero {
    private final String id;
    private int saldo;

    public Monedero() {
        this("Monedero-" + UUID.randomUUID());
    }

    public Monedero(String id) {
        this(id, 0);
    }

    public Monedero(String id, int saldo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo");
        }
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
        this.id = id.trim();
        this.saldo = saldo;
    }

    public void anadirMonedas(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        saldo += cantidad;
    }

    public boolean gastar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (cantidad > saldo) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }

    public int getSaldo() {
        return saldo;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Monedero that = (Monedero) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "id=" + id + " | saldo=" + saldo;
    }
}
