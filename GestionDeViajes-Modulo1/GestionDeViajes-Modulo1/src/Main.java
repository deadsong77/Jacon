import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorUsuarios gestor = new GestorUsuarios();
        GestorViajes gestorViajes = new GestorViajes();
        Scanner scanner = new Scanner(System.in);

        int siguienteID = 1;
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
                            continue;
                        }

                        switch(opcion2){
                            case 1 -> {
                                String id = String.valueOf(siguienteID);
                                siguienteID = siguienteID+1;
                                System.out.println("ID asignada de manera automatica: " + id);
                                System.out.println("Ingrese su nombre: " );
                                String nombre = scanner.nextLine();
                                System.out.println("Ingrese su telefono: " );
                                String telefono = scanner.nextLine();
                                System.out.println("Ingrese su correo: " );
                                String correo = scanner.nextLine();
                                gestor.registrarUsuario(id, nombre, telefono, correo);
                            }
                            case 2 -> {
                                System.out.print("Ingrese el ID del usuario a consultar: ");
                                String id = scanner.nextLine();
                                gestor.consultarDatosUsuario(id);
                            }
                            case 3 -> {
                                System.out.println("Ingrese la ID del usuario a modificar: " );
                                String id =scanner.nextLine();
                                System.out.println("Ingrese nuevo nombre: " );
                                String nuevoNombre = scanner.nextLine();
                                System.out.println("Ingrese nuevo telefono: " );
                                String nuevoTelefono = scanner.nextLine();
                                System.out.println("Ingrese nuevo correo: " );
                                String nuevoCorreo = scanner.nextLine();
                                gestor.modificarInformacion(id, nuevoNombre, nuevoTelefono, nuevoCorreo);
                            }
                            case 4 ->{
                                System.out.println("Ingrese ID para consultar su historial: ");
                                String id = scanner.nextLine();
                                gestor.consultarHistorialViajes(id);
                            }
                            case 5 -> {
                                System.out.println(" Ingrese ID de usuario: ");
                                String id = scanner.nextLine();
                                gestor.consultarCantidadViajes(id);
                            }
                            case 6 -> {
                                System.out.print("Ingrese el ID del usuario para simular el viaje: ");
                                String idUsuario = scanner.nextLine();
                                Usuario usuarioEncontrado = gestor.buscarUsuarioPorId(idUsuario);

                                if (usuarioEncontrado == null) {
                                    System.out.println("Error: No se encontró ningún usuario con el ID: " + idUsuario);
                                } else {
                                    System.out.print("Ingrese el ID del viaje (ej. V1): ");
                                    String idViaje = scanner.nextLine();

                                    System.out.print("Ingrese el ID del origen (ej. U1): ");
                                    String idOrigen = scanner.nextLine();
                                    System.out.print("Ingrese el nombre del origen: ");
                                    String nombreOrigen = scanner.nextLine();

                                    System.out.print("Ingrese el ID del destino (ej. U2): ");
                                    String idDestino = scanner.nextLine();
                                    System.out.print("Ingrese el nombre del destino: ");
                                    String nombreDestino = scanner.nextLine();

                                    System.out.print("Ingrese la distancia aproximada (km): ");
                                    int distancia = 0;
                                    try {
                                        distancia = Integer.parseInt(scanner.nextLine());
                                    } catch (NumberFormatException e) {
                                        System.out.println("Distancia no válida, se usará 0 km.");
                                    }

                                    Ubicacion origen = new Ubicacion(idOrigen, nombreOrigen);
                                    Ubicacion destino = new Ubicacion(idDestino, nombreDestino);

                                    java.util.List<String> ruta = new java.util.ArrayList<>();
                                    ruta.add(origen.getId());
                                    ruta.add(destino.getId());

                                    Conductor conductorSimulado = new Conductor(
                                            "C0",
                                            "Conductor Simulado",
                                            "000-000-0000",
                                            "Vehículo de prueba",
                                            "SIM-000",
                                            "DISPONIBLE"
                                    );

                                    Viaje viajeSimulado = new Viaje(
                                            idViaje,
                                            usuarioEncontrado,
                                            conductorSimulado,
                                            origen,
                                            destino,
                                            ruta,
                                            distancia,
                                            "COMPLETADO"
                                    );

                                    gestor.registrarViajeAUsuario(idUsuario, viajeSimulado);
                                    System.out.println("Viaje simulado agregado al historial de " + usuarioEncontrado.getNombre() + ".");
                                }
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