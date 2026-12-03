package modelo;

public class Flora extends Especie {
    private final String tipoPlanta;

    public Flora(String nombre, String nombreCientifico, int cantidad, String tipoPlanta) {
        super(nombre, nombreCientifico, cantidad);
        if (tipoPlanta == null || tipoPlanta.isBlank()) {
            throw new IllegalArgumentException("El tipo de planta es obligatorio.");
        }
        this.tipoPlanta = tipoPlanta.trim();
    }

    public String getTipoPlanta() { return tipoPlanta; }
    @Override public String getTipo() { return "FLORA"; }
    @Override public String getDatoAdicional() { return tipoPlanta; }
}
