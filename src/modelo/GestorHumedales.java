package modelo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GestorHumedales {
    private final ArrayList<Humedal> humedales = new ArrayList<>();

    public void agregarHumedal(Humedal humedal) {
        if (humedal == null) throw new IllegalArgumentException("El humedal no puede ser nulo.");
        if (buscarHumedal(humedal.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un humedal con ese ID.");
        }
        humedales.add(humedal);
    }

    public Humedal buscarHumedal(int id) {
        for (Humedal humedal : humedales) if (humedal.getId() == id) return humedal;
        return null;
    }

    public void modificarHumedal(int id, String nombre, String ubicacion, double area, String estado) {
        Humedal humedal = buscarHumedal(id);
        if (humedal == null) throw new IllegalArgumentException("No existe un humedal con ese ID.");
        humedal.modificarInformacion(nombre, ubicacion, area, estado);
    }

    public void agregarEspecie(int id, Especie especie) {
        Humedal humedal = buscarHumedal(id);
        if (humedal == null) throw new IllegalArgumentException("No existe un humedal con ese ID.");
        humedal.agregarEspecie(especie);
    }

    public List<Humedal> getHumedales() {
        return java.util.Collections.unmodifiableList(humedales);
    }

    public Map<String, Integer> contarEspeciesGeneral() {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (Humedal humedal : humedales) {
            for (Especie especie : humedal.getEspecies()) {
                String clave = especie.getNombre() + " (" + especie.getNombreCientifico() + ")";
                conteo.put(clave, conteo.getOrDefault(clave, 0) + especie.getCantidad());
            }
        }
        return conteo;
    }

    public String consultarConservacion(int id) {
        Humedal humedal = buscarHumedal(id);
        if (humedal == null) throw new IllegalArgumentException("No existe un humedal con ese ID.");
        return humedal.getEstadoConservacion();
    }

    public void reemplazarTodos(List<Humedal> nuevos) {
        if (nuevos == null) throw new IllegalArgumentException("La lista no puede ser nula.");
        humedales.clear();
        for (Humedal humedal : nuevos) agregarHumedal(humedal);
    }
}
