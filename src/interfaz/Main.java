package interfaz;

public class Main {
    public static void main(String[] args) {
        try {
            Menu menu = new Menu();
            menu.mostrarMenu();
        } catch (Exception e) {
            System.out.println("Error inesperado al iniciar el sistema: " + e.getMessage());
        }
    }
}
