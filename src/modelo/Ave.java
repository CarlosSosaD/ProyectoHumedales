package modelo;

public class Ave extends Especie {
    private final String tipoAlimentacion;

    public Ave(String nombre, String nombreCientifico, int cantidad, String tipoAlimentacion) {
        super(nombre, nombreCientifico, cantidad);
        if (tipoAlimentacion == null || tipoAlimentacion.isBlank()) {
            throw new IllegalArgumentException("El tipo de alimentacion es obligatorio.");
        }
        this.tipoAlimentacion = tipoAlimentacion.trim();
    }

    public String getTipoAlimentacion() { return tipoAlimentacion; }
    @Override public String getTipo() { return "AVE"; }
    @Override public String getDatoAdicional() { return tipoAlimentacion; }
}
