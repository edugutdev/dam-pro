package ies.puerto.es.mision3;


/**
 * @author edugutdev
 * @version 1.0.0
 */
public final class PuertaSecreta {
    private final String id;
    private final String codigo;
    private boolean abierta;

    public PuertaSecreta() {
        this("PuertaSecreta-" + UUID.randomUUID().toString(), "0000", false);
    }

    public PuertaSecreta(String id) {
        this(id, "0000", false);
    }

    public PuertaSecreta(String id, String codigo) {
        this(id, codigo, false);
    }

    public PuertaSecreta(String id, String codigo, boolean abierta) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo");
        }
        this.id = id.trim();
        if (codigo == null || codigo.isBlank() || codigo.length() != 4) {
            throw new IllegalArgumentException("El codigo debe tener 4 digitos");
        }
        this.codigo = codigo.trim();
        this.abierta = abierta;
    }

    public boolean intentarAbrir(String intento) {
        if (intento == null || intento.isBlank()){
            throw new IllegalArgumentException();
        }
        if (codigo.equals(intento)) {
            abierta = true;
            return true;
        }
        return false;
    }

    public void cerrar() {
        abierta = false;
    }

    public boolean estaAbierta() {
        return abierta;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        PuertaSecreta that = (PuertaSecreta) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "id=" + id + " | abierta=" + abierta;
    }
}
