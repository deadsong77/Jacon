import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorUsuarios gestor = new GestorUsuarios();
        GestorViajes gestorViajes = new GestorViajes();
        Scanner scanner = new Scanner(System.in);

        int opcion = -1;

        while (opcion != 0){
            System.out.println("\nSISTEMA DE GESTION DE VIAJES ===");
            System.out.println("1. Administracion de usuarios");
            System.out.println("2. Administrador de conductores");
            System.out.println("3. Administracion del mapa");
            System.out.println("4. Solicitar un viaje");
            System.out.println("5. Consultar viajes");
            System.out.println("6. Consultar historial de usuario");
            System.out.println("7. Consultar conductores disponibles");
            System.out.println("8. Consultar ultimas operaciones");
            System.out.println("9. Reportes y estadisticas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
                continue;
            }
            switch (opcion){
                case 1 -> {
                    int opcion2=-1;
                    while (opcion2!=0){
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
                            opcion2 = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Por favor, ingrese un número válido.");
                        }
                    switch(opcion2){
                        case 2 -> {
                            System.out.print("Ingrese el ID del usuario a consultar: ");
                            String id = scanner.nextLine();
                            gestor.consultarDatosUsuario(id);
                        }
                        case 0 -> System.out.println("Saliendo del módulo...");
                        default -> System.out.println("Opción no válida.");
                        }
                    }
                }
                case 2->{

                }
                case 6-> {
                    System.out.println("---HISTORIAL DE VIAJES DEL USUARIO---");
                    System.out.println("Ingresa el ID del Usuario: ");
                    String idUsuario = scanner.nextLine();
                    gestorViajes.consultarHistorialUsuario(idUsuario, gestor);
                }
            }
        }
    }
}