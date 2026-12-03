import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorUsuarios gestor = new GestorUsuarios();
        Scanner scanner = new Scanner(System.in);

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== MÓDULO 1: ADMINISTRACIÓN DE USUARIOS ===");
            System.out.println("1. Registrar nuevo usuario");
            System.out.println("2. Consultar datos de un usuario (Buscar por ID)");
            System.out.println("3. Modificar información personal");
            System.out.println("4. Consultar historial de viajes de un usuario");
            System.out.println("5. Consultar cantidad de viajes realizados");
            System.out.println("6. Simular nuevo viaje para un usuario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese ID único: ");
                    String id = scanner.nextLine();
                    System.out.print("Ingrese Nombre completo: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese Teléfono: ");
                    String telefono = scanner.nextLine();
                    System.out.print("Ingrese Correo electrónico: ");
                    String correo = scanner.nextLine();
                    gestor.registrarUsuario(id, nombre, telefono, correo);
                }
                case 2 -> {
                    System.out.print("Ingrese el ID del usuario a consultar: ");
                    String id = scanner.nextLine();
                    gestor.consultarDatosUsuario(id);
                }
                case 3 -> {
                    System.out.print("Ingrese el ID del usuario a modificar: ");
                    String id = scanner.nextLine();
                    if (gestor.buscarUsuarioPorId(id) != null) {
                        System.out.println("(Deje en blanco y presione Enter si no desea cambiar el dato)");
                        System.out.print("Nuevo nombre: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Nuevo teléfono: ");
                        String telefono = scanner.nextLine();
                        System.out.print("Nuevo correo: ");
                        String correo = scanner.nextLine();
                        gestor.modificarInformacion(id, nombre, telefono, correo);
                    } else {
                        System.out.println("Usuario no encontrado.");
                    }
                }
                case 4 -> {
                    System.out.print("Ingrese el ID del usuario: ");
                    String id = scanner.nextLine();
                    gestor.consultarHistorialViajes(id);
                }
                case 5 -> {
                    System.out.print("Ingrese el ID del usuario: ");
                    String id = scanner.nextLine();
                    gestor.consultarCantidadViajes(id);
                }
                case 6 -> {
                    System.out.print("Ingrese el ID del usuario: ");
                    String id = scanner.nextLine();
                    if (gestor.buscarUsuarioPorId(id) != null) {
                        System.out.print("ID del viaje: ");
                    } else {
                        System.out.println("Usuario no encontrado.");
                    }
                }
                case 0 -> System.out.println("Saliendo del módulo...");
                default -> System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }
}