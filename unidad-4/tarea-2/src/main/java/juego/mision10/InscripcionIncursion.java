git package juego.mision10;

import java.time.LocalDateTime;

/**
 * Clase relacionada con la inscripcion en una incursion
 * @author edugutdev
 * @version 1.0.0
 */
public class InscripcionIncursion {

    private final String codigo;
    private LocalDateTime inicio;
    private boolean retirada;

    /**
     * Constructor de la clase
     * @param codigo String codigo de la inscripcion
     * @param inicio LocalDateTime inicio de la incursion
     * @throws IllegalArgumentException si el codigo es nulo o esta en blanco o el inicio es nulo
     */
    public InscripcionIncursion(String codigo, LocalDateTime inicio) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (inicio == null) {
            throw new IllegalArgumentException();
        }
        this.codigo = codigo;
        this.inicio = inicio;
        this.retirada = false;
    }

    /**
     * Funcion que indica si se puede retirar la plaza, es decir, si faltan 24 horas o mas
     * @param solicitud LocalDateTime momento de la solicitud
     * @param inicio LocalDateTime momento de inicio de la incursion
     * @return boolean true si faltan 24 horas o mas
     * @throws IllegalArgumentException si alguna fecha es nula o la solicitud es posterior al inicio
     */
    public static boolean puedeRetirarse(LocalDateTime solicitud, LocalDateTime inicio) {
        if (solicitud == null || inicio == null) {
            throw new IllegalArgumentException();
        }
        if (solicitud.isAfter(inicio)) {
            throw new IllegalArgumentException();
        }
        Duration restante = Duration.between(solicitud, inicio);
        return restante.compareTo(Duration.ofHours(24)) >= 0;
    }

    /**
     * Funcion que retira la plaza si se cumple el plazo y sigue activa
     * @param solicitud LocalDateTime momento de la solicitud
     * @return boolean true si la plaza se ha retirado
     * @throws IllegalArgumentException si la solicitud es nula o posterior al inicio
     */
    public boolean retirarse(LocalDateTime solicitud) {
        boolean enPlazo = puedeRetirarse(solicitud, inicio);
        if (!enPlazo || retirada) {
            return false;
        }
        retirada = true;
        return true;
    }

    @Override
    public String toString() {
        return codigo + " | inicio: " + inicio + " | retirada: " + retirada;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InscripcionIncursion otra = (InscripcionIncursion) obj;
        return Objects.equals(codigo, otra.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
