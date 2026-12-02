package juego.mision09;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Clase relacionada con el aventurero del gremio
 * @author edugutdev
 * @version 1.0.0
 */
public class Aventurero {

    private final String alias;
    private LocalDate fechaIngreso;

    /**
     * Constructor de la clase
     * @param alias String alias del aventurero
     * @param fechaIngreso LocalDate fecha de ingreso en el gremio
     * @throws IllegalArgumentException si el alias es nulo o esta en blanco o la fecha es nula
     */
    public Aventurero(String alias, LocalDate fechaIngreso) {
        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (fechaIngreso == null) {
            throw new IllegalArgumentException();
        }
        this.alias = alias;
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Funcion que calcula el primer dia del mes de ingreso
     * @return LocalDate con el dia uno del mes de ingreso
     */
    public LocalDate inicioMesIngreso() {
        return fechaIngreso.withDayOfMonth(1);
    }


    @Override
    public String toString() {
        return alias + " | ingreso: " + fechaIngreso;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Aventurero otro = (Aventurero) obj;
        return Objects.equals(alias, otro.alias);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alias);
    }
}
