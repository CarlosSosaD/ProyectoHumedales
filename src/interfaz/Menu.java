package interfaz;

import modelo.*;
import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class Menu {
    private final GestorHumedales gestor;
    private final Archivo archivo;
    private final Scanner teclado;

    public Menu() {
        gestor = new GestorHumedales();
        archivo = new Archivo("humedales.txt");
        teclado = new Scanner(System.in);
        cargarInicial();
    }

    private void cargarInicial() {
        try {
            gestor.reemplazarTodos(archivo.cargarHumedales());
            System.out.println("Se cargaron " + gestor.getHumedales().size() + " humedales.");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("No fue posible cargar los datos: " + e.getMessage());
            System.out.println("El programa continuara con la lista vacia. Revisa humedales.txt.");
        }
    }

    public void mostrarMenu() {
        boolean continuar = true;
        while (continuar) {
            try {
                System.out.println("\\n===== SISTEMA DE GESTION DE HUMEDALES =====");
                System.out.println("1. Listar humedales");
                System.out.println("2. Agregar humedal");
                System.out.println("3. Modificar humedal");
                System.out.println("4. Agregar ejemplares de especie");
                System.out.println("5. Conteo general por especie");
                System.out.println("6. Conteo de especies por humedal");
                System.out.println("7. Consultar estado de conservacion");
                System.out.println("8. Guardar informacion");
                System.out.println("9. Salir");
                int opcion = leerEntero("Seleccione una opcion: ");

                switch (opcion) {
                    case 1: listarHumedales(); break;
                    case 2: agregarHumedal(); break;
                    case 3: modificarHumedal(); break;
                    case 4: agregarEspecie(); break;
                    case 5: conteoGeneral(); break;
                    case 6: conteoPorHumedal(); break;
                    case 7: consultarConservacion(); break;
                    case 8: guardar(); break;
                    case 9:
                        guardar();
                        continuar = false;
                        System.out.println("Programa finalizado.");
                        break;
                    default: System.out.println("Seleccione una opcion entre 1 y 9.");
                }
            } catch (Exception e) {
                System.out.println("No se pudo completar la operacion: " + e.getMessage());
            }
        }
    }

    private void listarHumedales() {
        if (gestor.getHumedales().isEmpty()) {
            System.out.println("No hay humedales cargados.");
            return;
        }
        for (Humedal h : gestor.getHumedales()) System.out.println(h);
    }

    private void agregarHumedal() {
        int id = leerEntero("ID: ");
        String nombre = leerTexto("Nombre: ");
        String ubicacion = leerTexto("Ubicacion: ");
        double area = leerDecimal("Area en hectareas: ");
        String estado = leerTexto("Estado de conservacion: ");
        gestor.agregarHumedal(new Humedal(id, nombre, ubicacion, area, estado));
        System.out.println("Humedal agregado.");
    }

    private void modificarHumedal() {
        int id = leerEntero("ID del humedal que desea modificar: ");
        String nombre = leerTexto("Nuevo nombre: ");
        String ubicacion = leerTexto("Nueva ubicacion: ");
        double area = leerDecimal("Nueva area en hectareas: ");
        String estado = leerTexto("Nuevo estado de conservacion: ");
        gestor.modificarHumedal(id, nombre, ubicacion, area, estado);
        System.out.println("Humedal modificado.");
    }

    private void agregarEspecie() {
        int id = leerEntero("ID del humedal: ");
        System.out.println("Tipo de ejemplar: 1. Ave  2. Fauna  3. Flora");
        int tipo = leerEntero("Seleccione: ");
        String nombre = leerTexto("Nombre comun: ");
        String cientifico = leerTexto("Nombre cientifico: ");
        int cantidad = leerEntero("Cantidad de ejemplares: ");
        String dato = leerTexto(tipo == 1 ? "Tipo de alimentacion: "
                : tipo == 2 ? "Tipo de animal: " : "Tipo de planta: ");

        Especie especie;
        switch (tipo) {
            case 1: especie = new Ave(nombre, cientifico, cantidad, dato); break;
            case 2: especie = new Fauna(nombre, cientifico, cantidad, dato); break;
            case 3: especie = new Flora(nombre, cientifico, cantidad, dato); break;
            default: throw new IllegalArgumentException("Tipo de ejemplar no valido.");
        }
        gestor.agregarEspecie(id, especie);
        System.out.println("Ejemplares agregados.");
    }

    private void conteoGeneral() {
        Map<String, Integer> conteo = gestor.contarEspeciesGeneral();
        if (conteo.isEmpty()) {
            System.out.println("Todavia no hay especies registradas.");
            return;
        }
        for (Map.Entry<String, Integer> entrada : conteo.entrySet()) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue() + " ejemplares");
        }
    }

    private void conteoPorHumedal() {
        int id = leerEntero("ID del humedal: ");
        Humedal h = gestor.buscarHumedal(id);
        if (h == null) throw new IllegalArgumentException("No existe un humedal con ese ID.");
        System.out.println("Ejemplares en " + h.getNombre() + ":");
        if (h.getEspecies().isEmpty()) System.out.println("No hay especies registradas.");
        for (Especie e : h.getEspecies()) System.out.println(e);
        System.out.println("Total de ejemplares: " + h.contarEjemplares());
    }

    private void consultarConservacion() {
        int id = leerEntero("ID del humedal: ");
        System.out.println("Estado de conservacion: " + gestor.consultarConservacion(id));
    }

    private void guardar() {
        try {
            archivo.guardarHumedales(gestor.getHumedales());
            System.out.println("Informacion guardada en humedales.txt.");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    private int leerEntero(String mensaje) {
        try {
            System.out.print(mensaje);
            return Integer.parseInt(teclado.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debe ingresar un numero entero.", e);
        }
    }

    private double leerDecimal(String mensaje) {
        try {
            System.out.print(mensaje);
            return Double.parseDouble(teclado.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debe ingresar un numero valido.", e);
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        String texto = teclado.nextLine().trim();
        if (texto.isBlank()) throw new IllegalArgumentException("Este campo no puede quedar vacio.");
        if (texto.contains(";") || texto.contains("\\n") || texto.contains("\\r")) {
            throw new IllegalArgumentException("No use punto y coma ni saltos de linea.");
        }
        return texto;
    }
}
