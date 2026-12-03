package modelo;

public class Fauna extends Especie {
    private final String tipoAnimal;

    public Fauna(String nombre, String nombreCientifico, int cantidad, String tipoAnimal) {
        super(nombre, nombreCientifico, cantidad);
        if (tipoAnimal == null || tipoAnimal.isBlank()) {
            throw new IllegalArgumentException("El tipo de animal es obligatorio.");
        }
        this.tipoAnimal = tipoAnimal.trim();
    }

    public String getTipoAnimal() { return tipoAnimal; }
    @Override public String getTipo() { return "FAUNA"; }
    @Override public String getDatoAdicional() { return tipoAnimal; }
}
