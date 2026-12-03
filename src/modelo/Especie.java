package modelo;

public abstract class Especie {
    private final String nombre;
    private final String nombreCientifico;
    private int cantidad;

    public Especie(String nombre, String nombreCientifico, int cantidad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la especie es obligatorio.");
        }
        if (nombreCientifico == null || nombreCientifico.isBlank()) {
            throw new IllegalArgumentException("El nombre cientifico es obligatorio.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.nombre = nombre.trim();
        this.nombreCientifico = nombreCientifico.trim();
        this.cantidad = cantidad;
    }

    public String getNombre() { return nombre; }
    public String getNombreCientifico() { return nombreCientifico; }
    public int getCantidad() { return cantidad; }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.cantidad = cantidad;
    }

    public abstract String getTipo();
    public abstract String getDatoAdicional();

    @Override
    public String toString() {
        return getTipo() + " | " + nombre + " (" + nombreCientifico + ") | "
                + cantidad + " ejemplares | " + getDatoAdicional();
    }
}
