package ies.puerto.es.mision5;


/**
 * @author edugutdev
 * @version 1.0.0
 */
public final class CronometroCarrera {
    private final String id;
    private int vueltas;
    private int mejorTiempo;

    public CronometroCarrera() {
        this("CronometroCarrera-" + UUID.randomUUID());
    }

    public CronometroCarrera(String id) {
        this(id, 0, 0);
    }

    public CronometroCarrera(String id, int vueltas, int mejorTiempo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo");
        }
        if (vueltas < 0) {
            throw new IllegalArgumentException("Las vueltas no pueden ser negativas");
        }
        if (vueltas == 0 && mejorTiempo != 0) {
            throw new IllegalArgumentException("Sin vueltas el mejor tiempo debe ser 0");
        }
        if (vueltas > 0 && mejorTiempo <= 0) {
            throw new IllegalArgumentException("Con vueltas el mejor tiempo debe ser positivo");
        }
        this.id = id.trim();
        this.vueltas = vueltas;
        this.mejorTiempo = mejorTiempo;
    }

    public void registrarVuelta(int segundos) {
        if (segundos <= 0) {
            throw new IllegalArgumentException("Los segundos deben ser positivos");
        }
        if (vueltas == 0 || segundos < mejorTiempo) {
            mejorTiempo = segundos;
        }
        vueltas++;
    }

    public int getVueltas() {
        return vueltas;
    }

    public int getMejorTiempo() {
        return mejorTiempo;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        CronometroCarrera that = (CronometroCarrera) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "id=" + id + " | vueltas=" + vueltas + " | mejorTiempo=" + mejorTiempo;
    }
}
