package ies.puerto.es.mision4;

/**
 * @author edugutdev
 * @version 1.0.0
 */
public final class RobotExplorador {
    private final String id;
    private int energia;
    private final int energiaMaxima;

    public RobotExplorador() {
        this("RobotExplorador-" + UUID.randomUUID());
    }

    public RobotExplorador(String id) {
        this(id, 10, 10);
    }

    public RobotExplorador(String id, int energiaMaxima) {
        this(id, energiaMaxima, energiaMaxima);
    }

    public RobotExplorador(String id, int energia, int energiaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo");
        }
        if (energiaMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        if (energia < 0 || energia > energiaMaxima) {
            throw new IllegalArgumentException("La energía debe estar entre 0 y la capacidad");
        }
        this.id = id.trim();
        this.energia = energia;
        this.energiaMaxima = energiaMaxima;
    }

    public boolean consumirEnergia(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (cantidad > energia) {
            return false;
        }
        energia -= cantidad;
        return true;
    }

    public void recargar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        int espacioLibre = energiaMaxima - energia;
        if (cantidad >= espacioLibre) {
            energia = energiaMaxima;
            return;
        }
        energia += cantidad;
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        RobotExplorador that = (RobotExplorador) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "id=" + id + " | energia=" + energia + " | energiaMaxima=" + energiaMaxima;
    }
}
