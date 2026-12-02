package juego.mision04;

import java.time.LocalDateTime;

/**
 * Clase relacionada con el portal de incursion
 * @author edugutdev
 * @version 1.0.0
 */
public final class Portal {

    /**
     * Constructor por defecto de la clase
     */
    private Portal() {
    }

    /**
     * Funcion que indica si el portal esta cerrado, es decir, si faltan menos de 12 horas
     * @param llegada LocalDateTime momento de llegada al portal
     * @param inicioIncursion LocalDateTime momento de inicio de la incursion
     * @return boolean true si el portal esta cerrado
     * @throws IllegalArgumentException si falta alguna fecha o la llegada es posterior al inicio
     */
    public static boolean portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion) {
        if (llegada == null || inicioIncursion == null) {
            throw new IllegalArgumentException();
        }
        if (llegada.isAfter(inicioIncursion)) {
            throw new IllegalArgumentException();
        }
        Duration restante = Duration.between(llegada, inicioIncursion);
        return restante.compareTo(Duration.ofHours(12)) < 0;
    }
}
