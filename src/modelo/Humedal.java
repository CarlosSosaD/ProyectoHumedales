package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Humedal {
    private final int id;
    private String nombre;
    private String ubicacion;
    private double area;
    private String estadoConservacion;
    private final ArrayList<Especie> especies;

    public Humedal(int id, String nombre, String ubicacion, double area, String estadoConservacion) {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        validarTexto(nombre, "El nombre");
        validarTexto(ubicacion, "La ubicacion");
        validarTexto(estadoConservacion, "El estado de conservacion");
        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("El area debe ser un numero mayor que cero.");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.ubicacion = ubicacion.trim();
        this.area = area;
        this.estadoConservacion = estadoConservacion.trim();
        this.especies = new ArrayList<>();
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException(campo + " es obligatorio.");
    }

    public void agregarEspecie(Especie especie) {
        if (especie == null) throw new IllegalArgumentException("La especie no puede ser nula.");
        especies.add(especie);
    }

    public void modificarInformacion(String nombre, String ubicacion, double area, String estado) {
        validarTexto(nombre, "El nombre");
        validarTexto(ubicacion, "La ubicacion");
        validarTexto(estado, "El estado de conservacion");
        if (!Double.isFinite(area) || area <= 0) throw new IllegalArgumentException("El area debe ser mayor que cero.");
        this.nombre = nombre.trim();
        this.ubicacion = ubicacion.trim();
        this.area = area;
        this.estadoConservacion = estado.trim();
    }

    public int contarEjemplares() {
        int total = 0;
        for (Especie especie : especies) total += especie.getCantidad();
        return total;
    }

    public int contarPorEspecie(String nombre, String nombreCientifico) {
        int total = 0;
        for (Especie especie : especies) {
            if (especie.getNombre().equalsIgnoreCase(nombre)
                    && especie.getNombreCientifico().equalsIgnoreCase(nombreCientifico)) {
                total += especie.getCantidad();
            }
        }
        return total;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public double getArea() { return area; }
    public String getEstadoConservacion() { return estadoConservacion; }
    public List<Especie> getEspecies() { return Collections.unmodifiableList(especies); }

    @Override
    public String toString() {
        return id + " - " + nombre + " | " + ubicacion + " | " + area
                + " hectareas | Conservacion: " + estadoConservacion;
    }
}
