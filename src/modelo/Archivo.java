package modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;



public class Archivo {

    private final Path rutaArchivo;

    public Archivo(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            throw new IllegalArgumentException("El nombre del archivo es obligatorio.");
        }

        this.rutaArchivo = Path.of(
            System.getProperty("user.dir"), nombreArchivo
        ).toAbsolutePath().normalize();
    }

    public List<Humedal> cargarHumedales() throws IOException {

        if (!Files.exists(rutaArchivo)) {
            crearArchivoInicial();
        }

        List<Humedal> lista = new ArrayList<>();
        Set<Integer> ids = new HashSet<>();

        try (BufferedReader lector = Files.newBufferedReader(
                rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank() || linea.stripLeading().startsWith("#")) {
                    continue;
                }

                String[] d = linea.split(";", -1);

                try {
                    if (d[0].equals("H") && d.length == 6) {
                        int id = Integer.parseInt(d[1]);

                        if (!ids.add(id)) {
                            throw new IllegalArgumentException("ID repetido.");
                        }

                        lista.add(new Humedal(
                            id, d[2], d[3],
                            Double.parseDouble(d[4]), d[5]
                        ));

                    } else if (d[0].equals("E") && d.length == 7) {

                        int id = Integer.parseInt(d[1]);
                        Humedal humedal = buscarEnLista(lista, id);

                        if (humedal == null) {
                            throw new IllegalArgumentException(
                                "La especie hace referencia a un humedal inexistente."
                            );
                        }

                        String nombre = d[3];
                        String cientifico = d[4];
                        int cantidad = Integer.parseInt(d[5]);

                        Especie especie;

                        switch (d[2]) {
                            case "AVE":
                                especie = new Ave(nombre, cientifico, cantidad, d[6]);
                                break;
                            case "FAUNA":
                                especie = new Fauna(nombre, cientifico, cantidad, d[6]);
                                break;
                            case "FLORA":
                                especie = new Flora(nombre, cientifico, cantidad, d[6]);
                                break;
                            default:
                                throw new IllegalArgumentException("Tipo desconocido.");
                        }

                        humedal.agregarEspecie(especie);

                    } else {
                        throw new IllegalArgumentException("Formato incorrecto.");
                    }

                } catch (RuntimeException ex) {
                    throw new IOException(
                        "Error en la linea " + numeroLinea + ": " + ex.getMessage(), ex
                    );
                }
            }
        }

        if (lista.size() < 5) {
            throw new IOException("Se necesitan al menos 5 humedales.");
        }

        return lista;
    }

    private void crearArchivoInicial() throws IOException {

        Path carpeta = rutaArchivo.getParent();

        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }

        try (BufferedWriter escritor = Files.newBufferedWriter(
                rutaArchivo, StandardCharsets.UTF_8)) {

            escritor.write("H;1;La Babilla;Sur de Cali;3.5;Bueno");
            escritor.newLine();

            escritor.write("H;2;El Cisne;Norte de Cali;2.8;Regular");
            escritor.newLine();

            escritor.write("H;3;Panamericano;Sur de Cali;5.0;Bueno");
            escritor.newLine();

            escritor.write("H;4;Las Garzas;Sur de Cali;4.2;Regular");
            escritor.newLine();

            escritor.write("H;5;Charco Azul;Oriente de Cali;6.0;Malo");
            escritor.newLine();
        }
    }

    public void guardarHumedales(List<Humedal> humedales) throws IOException {

        if (humedales == null) {
            throw new IllegalArgumentException("Lista nula.");
        }

        try (BufferedWriter escritor = Files.newBufferedWriter(
                rutaArchivo, StandardCharsets.UTF_8)) {

            for (Humedal h : humedales) {

                escritor.write("H;" + limpiar(h.getId() + "") + ";"
                    + limpiar(h.getNombre()) + ";"
                    + limpiar(h.getUbicacion()) + ";"
                    + h.getArea() + ";"
                    + limpiar(h.getEstadoConservacion()));

                escritor.newLine();

                for (Especie e : h.getEspecies()) {

                    escritor.write("E;" + h.getId() + ";"
                        + e.getTipo() + ";"
                        + limpiar(e.getNombre()) + ";"
                        + limpiar(e.getNombreCientifico()) + ";"
                        + e.getCantidad() + ";"
                        + limpiar(e.getDatoAdicional()));

                    escritor.newLine();
                }
            }
        }
    }

    private String limpiar(String texto) {
        if (texto == null || texto.contains(";")
                || texto.contains("\n") || texto.contains("\r")) {
            throw new IllegalArgumentException("Campo no válido.");
        }

        return texto.trim();
    }

    private Humedal buscarEnLista(List<Humedal> lista, int id) {
        for (Humedal h : lista) {
            if (h.getId() == id) {
                return h;
            }
        }

        return null;
    }
}

