import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        GestorUsuarios gestor = new GestorUsuarios();
        GestorConductor gestorConductor = new GestorConductor();
        Mapa mapa = new Mapa();
        GestorViajes gestorViajes = new GestorViajes();
        Stack<String> ultimasOperaciones = new Stack<>();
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
                    int opcionC = -1;
                    while (opcionC != 0) {
                        System.out.println("\n=== MÓDULO 2: ADMINISTRACIÓN DE CONDUCTORES ===");
                        System.out.println("1. Registrar nuevo conductor");
                        System.out.println("2. Mostrar todos los conductores");
                        System.out.println("3. Buscar conductor por ID");
                        System.out.println("4. Conectar conductor (poner disponible en cola)");
                        System.out.println("5. Desconectar conductor");
                        System.out.println("0. Volver al menú principal");
                        System.out.print("Seleccione una opción: ");

                        try {
                            opcionC = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Por favor, ingrese un número válido.");
                            continue;
                        }

                        switch (opcionC) {
                            case 1 -> {
                                System.out.print("Nombre del conductor: ");
                                String nombre = scanner.nextLine();
                                System.out.print("Teléfono: ");
                                String telefono = scanner.nextLine();
                                System.out.print("Vehículo: ");
                                String vehiculo = scanner.nextLine();
                                System.out.print("Placas: ");
                                String placas = scanner.nextLine();

                                Conductor nuevo = gestorConductor.RegistrarConductor(nombre, telefono, vehiculo, placas);
                                ultimasOperaciones.push("Conductor registrado: " + nuevo.getNombre() + " (" + nuevo.getID() + ")");
                                System.out.println("Conductor registrado con ID: " + nuevo.getID() + " (Estado: DESCONECTADO).");
                            }
                            case 2 -> gestorConductor.MostrarConductor();
                            case 3 -> {
                                System.out.print("Ingrese el ID del conductor (ej. C1): ");
                                String idC = scanner.nextLine();
                                Conductor encontrado = gestorConductor.BuscarConductor(idC);
                                if (encontrado != null) {
                                    System.out.println(encontrado);
                                } else {
                                    System.out.println("Conductor no encontrado.");
                                }
                            }
                            case 4 -> {
                                System.out.print("Ingrese el ID del conductor a conectar: ");
                                String idC = scanner.nextLine();
                                gestorConductor.ConectarConductor(idC);
                                ultimasOperaciones.push("Intento de conexión conductor: " + idC.trim().toUpperCase());
                            }
                            case 5 -> {
                                System.out.print("Ingrese el ID del conductor a desconectar: ");
                                String idC = scanner.nextLine();
                                gestorConductor.DesconectarConductor(idC);
                                ultimasOperaciones.push("Intento de desconexión conductor: " + idC.trim().toUpperCase());
                            }
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción no válida.");
                        }
                    }
                }
                case 3 -> {
                    int opcionM = -1;
                    while (opcionM != 0) {
                        System.out.println("\n=== MÓDULO 3: ADMINISTRACIÓN DEL MAPA ===");
                        System.out.println("1. Mostrar ubicaciones");
                        System.out.println("2. Mostrar mapa completo (ubicaciones y conexiones)");
                        System.out.println("3. Consultar conexiones de una ubicación");
                        System.out.println("4. Registrar nueva ubicación");
                        System.out.println("5. Registrar nueva conexión (calle)");
                        System.out.println("6. Calcular ruta más corta (Dijkstra)");
                        System.out.println("0. Volver al menú principal");
                        System.out.print("Seleccione una opción: ");

                        try {
                            opcionM = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Por favor, ingrese un número válido.");
                            continue;
                        }

                        switch (opcionM) {
                            case 1 -> mapa.MostrarUbicaciones();
                            case 2 -> mapa.MostrarMapaTexto();
                            case 3 -> {
                                System.out.print("Ingrese el ID de la ubicación (ej. A): ");
                                String idU = scanner.nextLine();
                                mapa.ConsultarConexiones(idU);
                            }
                            case 4 -> {
                                System.out.print("ID de la nueva ubicación (ej. H): ");
                                String idU = scanner.nextLine();
                                System.out.print("Nombre de la ubicación: ");
                                String nombreU = scanner.nextLine();
                                if (mapa.RegistrarUbicacion(idU, nombreU)) {
                                    ultimasOperaciones.push("Ubicación agregada al mapa: " + idU.trim().toUpperCase() + " - " + nombreU);
                                    System.out.println("Ubicación registrada correctamente.");
                                } else {
                                    System.out.println("Error: Esa ubicación ya existe.");
                                }
                            }
                            case 5 -> {
                                System.out.print("ID origen: ");
                                String orig = scanner.nextLine();
                                System.out.print("ID destino: ");
                                String dest = scanner.nextLine();
                                System.out.print("Distancia en km: ");
                                try {
                                    int dist = Integer.parseInt(scanner.nextLine());
                                    if (mapa.RegistrarConexion(orig, dest, dist)) {
                                        ultimasOperaciones.push("Conexión agregada: " + orig.trim().toUpperCase() + " <-> " + dest.trim().toUpperCase() + " (" + dist + " km)");
                                        System.out.println("Conexión registrada correctamente.");
                                    } else {
                                        System.out.println("Error: Verifica que ambas ubicaciones existan, sean distintas y la distancia sea positiva.");
                                    }
                                } catch (NumberFormatException e) {
                                    System.out.println("Distancia no válida.");
                                }
                            }
                            case 6 -> {
                                System.out.print("ID origen: ");
                                String orig = scanner.nextLine();
                                System.out.print("ID destino: ");
                                String dest = scanner.nextLine();
                                Dijkstra.mostrarRuta(mapa, orig, dest);
                            }
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción no válida.");
                        }
                    }
                }
                case 4 -> {
                    System.out.println("\n=== SOLICITAR UN VIAJE ===");
                    System.out.print("Ingrese el ID del usuario: ");
                    String idUsuario = scanner.nextLine();
                    Usuario usuario = gestor.buscarUsuarioPorId(idUsuario);
                    if (usuario == null) {
                        System.out.println("Error: Usuario no encontrado.");
                        break;
                    }

                    mapa.MostrarUbicaciones();
                    System.out.print("Ingrese el ID de origen (ej. A): ");
                    String idOrigen = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Ingrese el ID de destino (ej. D): ");
                    String idDestino = scanner.nextLine().trim().toUpperCase();

                    if (idOrigen.equals(idDestino)) {
                        System.out.println("Error: El origen y el destino no pueden ser iguales.");
                        break;
                    }

                    Dijkstra.Resultado resultado = Dijkstra.calcularRuta(mapa, idOrigen, idDestino);
                    if (!resultado.existeRuta()) {
                        System.out.println("Error: No existe ubicación o no hay ruta disponible entre esos puntos.");
                        break;
                    }

                    Conductor conductor = gestorConductor.AsignarConductor();
                    if (conductor == null) {
                        System.out.println("No hay conductores conectados disponibles en la cola de espera.");
                        break;
                    }

                    Ubicacion origen = mapa.getUbicaciones().get(idOrigen);
                    Ubicacion destino = mapa.getUbicaciones().get(idDestino);

                    boolean creado = gestorViajes.registrarViaje(
                            usuario,
                            conductor,
                            origen,
                            destino,
                            resultado.getRuta(),
                            resultado.getDistanciaTotal()
                    );

                    if (creado) {
                        ultimasOperaciones.push("Viaje asignado a " + usuario.getNombre() + " con conductor " + conductor.getNombre() + " (" + idOrigen + " -> " + idDestino + ")");
                        System.out.println("¡Viaje asignado con éxito!");
                        System.out.println("Conductor: " + conductor.getNombre() + " (" + conductor.getVehiculo() + " - " + conductor.getPlacas() + ")");
                        System.out.println("Ruta óptima: " + String.join(" -> ", resultado.getRuta()) + " (" + resultado.getDistanciaTotal() + " km)");
                    } else {
                        gestorConductor.LiberarConductor(conductor);
                        System.out.println("Error al registrar el viaje.");
                    }
                }
                case 5 -> {
                    int opcionV = -1;
                    while (opcionV != 0) {
                        System.out.println("\n=== MÓDULO 4: CONSULTAR Y GESTIONAR VIAJES ===");
                        System.out.println("1. Mostrar todos los viajes");
                        System.out.println("2. Buscar viaje por ID");
                        System.out.println("3. Completar o cancelar un viaje");
                        System.out.println("0. Volver al menú principal");
                        System.out.print("Seleccione una opción: ");

                        try {
                            opcionV = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Por favor, ingrese un número válido.");
                            continue;
                        }

                        switch (opcionV) {
                            case 1 -> gestorViajes.mostrarViaje();
                            case 2 -> {
                                System.out.print("Ingrese el ID del viaje (ej. V1): ");
                                String idV = scanner.nextLine();
                                Viaje v = gestorViajes.buscarViaje(idV);
                                if (v != null) {
                                    System.out.println(v);
                                } else {
                                    System.out.println("Viaje no encontrado.");
                                }
                            }
                            case 3 -> {
                                System.out.print("Ingrese el ID del viaje (ej. V1): ");
                                String idV = scanner.nextLine();
                                Viaje v = gestorViajes.buscarViaje(idV);
                                if (v == null) {
                                    System.out.println("Viaje no encontrado.");
                                    break;
                                }

                                System.out.print("Seleccione nuevo estado (1 = COMPLETADO, 2 = CANCELADO): ");
                                String opEstado = scanner.nextLine().trim();
                                String nuevoEstado = opEstado.equals("1") ? "COMPLETADO" : opEstado.equals("2") ? "CANCELADO" : "";

                                if (nuevoEstado.isEmpty()) {
                                    System.out.println("Opción de estado no válida.");
                                    break;
                                }

                                if (gestorViajes.cambiarEstadoViaje(idV, nuevoEstado)) {
                                    gestorConductor.LiberarConductor(v.getConductor());
                                    ultimasOperaciones.push("Viaje " + v.getId() + " marcado como " + nuevoEstado);
                                    System.out.println("Viaje actualizado a " + nuevoEstado + " y conductor " + v.getConductor().getNombre() + " devuelto a la cola.");
                                } else {
                                    System.out.println("No se pudo cambiar el estado (el viaje ya estaba completado o cancelado).");
                                }
                            }
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción no válida.");
                        }
                    }
                }
                case 6-> {
                    System.out.println("---HISTORIAL DE VIAJES DEL USUARIO---");
                    System.out.println("Ingresa el ID del Usuario: ");
                    String idUsuario = scanner.nextLine();
                    gestorViajes.consultarHistorialUsuario(idUsuario, gestor);
                }
                case 7 -> {
                    System.out.println("\n=== LISTADO DE CONDUCTORES Y ESTADOS ===");
                    gestorConductor.MostrarConductor();
                }
                case 8 -> {
                    System.out.println("\n=== ÚLTIMAS OPERACIONES (MÁS RECIENTE PRIMERO) ===");
                    if (ultimasOperaciones.isEmpty()) {
                        System.out.println("Aún no se han realizado operaciones en esta sesión.");
                    } else {
                        Stack<String> copia = (Stack<String>) ultimasOperaciones.clone();
                        int num = 1;
                        while (!copia.isEmpty()) {
                            System.out.println((num++) + ". " + copia.pop());
                        }
                    }
                }
                case 9 -> {
                    System.out.println("\n=== REPORTES Y ESTADÍSTICAS DEL SISTEMA ===");
                    System.out.println("Ubicaciones activas en el mapa: " + mapa.getUbicaciones().size());
                    System.out.println("Operaciones registradas en sesión: " + ultimasOperaciones.size());
                    System.out.println("\n--- Resumen de Viajes ---");
                    gestorViajes.mostrarViaje();
                    System.out.println("\n--- Resumen de Conductores ---");
                    gestorConductor.MostrarConductor();
                }
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }
}