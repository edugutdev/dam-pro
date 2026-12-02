package juego.mision07;

/**
 * Clase relacionada con el escudo runico
 * @author edugutdev
 * @version 1.0.0
 */
public class EscudoRunico {

    private final String nombre;
    private int energia;

    /**
     * Constructor de la clase
     * @param nombre String nombre del escudo
     * @param energia int energia inicial del escudo
     * @throws IllegalArgumentException si el nombre es nulo o esta en blanco o la energia no esta entre 0 y 100
     */
    public EscudoRunico(String nombre, int energia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        this.energia = energia;
    }

    /**
     * Funcion que bloquea un ataque gastando 25 puntos de energia
     * @return boolean true si el escudo ha bloqueado
     */
    public boolean bloquear() {
        if (energia < 25) {
            return false;
        }
        energia = energia - 25;
        return true;
    }

    /**
     * Funcion que recarga 40 puntos de energia hasta un maximo de 100
     * @return int con la energia resultante
     */
    public int recargar() {
        energia = Math.min(100, energia + 40);
        return energia;
    }

    @Override
    public String toString() {
        return nombre + " | energía: " + energia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EscudoRunico otro = (EscudoRunico) obj;
        return Objects.equals(nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
