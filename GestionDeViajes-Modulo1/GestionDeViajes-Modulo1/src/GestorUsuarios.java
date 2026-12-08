import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorUsuarios {
    private Map<String, Usuario> usuarios;

    public GestorUsuarios() {
        this.usuarios = new HashMap<>();
    }

    public boolean registrarUsuario(String id, String nombre, String telefono, String correo) {
        id = id.trim().toUpperCase();
        if (usuarios.containsKey(id)) {
            System.out.println("Error: Ya existe un usuario registrado con el ID '" + id + "'.");
            return false;
        }
        Usuario nuevoUsuario = new Usuario(id, nombre, telefono, correo);
        usuarios.put(id, nuevoUsuario);
        System.out.println("Usuario registrado exitosamente.");
        return true;
    }

    public Usuario buscarUsuarioPorId(String id) {
        if (id == null) return null;
        return usuarios.get(id.trim().toUpperCase());
    }


    public void consultarDatosUsuario(String id) {
        Usuario usuario = buscarUsuarioPorId(id);
        if (usuario != null) {
            System.out.println(usuario);
        } else {
            System.out.println("No se encontró ningún usuario con el ID: " + id);
        }
    }


    public boolean modificarInformacion(String id, String nuevoNombre, String nuevoTelefono, String nuevoCorreo) {
        Usuario usuario = buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Error: Usuario no encontrado.");
            return false;
        }

        if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
            usuario.setNombre(nuevoNombre);
        }
        if (nuevoTelefono != null && !nuevoTelefono.trim().isEmpty()) {
            usuario.setTelefono(nuevoTelefono);
        }
        if (nuevoCorreo != null && !nuevoCorreo.trim().isEmpty()) {
            usuario.setCorreo(nuevoCorreo);
        }

        System.out.println("Información actualizada correctamente.");
        return true;
    }


    public void consultarHistorialViajes(String id) {
        Usuario usuario = buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Error: Usuario no encontrado.");
            return;
        }

        List<Viaje> historial = usuario.getHistorialViajes();
        System.out.println("=== Historial de viajes de " + usuario.getNombre() + " ===");
        if (historial.isEmpty()) {
            System.out.println("El usuario aún no tiene viajes registrados.");
        } else {
            for (Viaje v : historial) {
                System.out.println(v);
            }
        }
    }

    public void consultarCantidadViajes(String id) {
        Usuario usuario = buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Error: Usuario no encontrado.");
            return;
        }
        System.out.println("El usuario " + usuario.getNombre() + " ha realizado " +
                usuario.getCantidadViajes() + " viaje(s).");
    }

    // Metodo auxiliar para cargar viajes de prueba
    public void registrarViajeAUsuario(String idUsuario, Viaje viaje) {
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (usuario != null) {
            usuario.agregarViaje(viaje);
        }
    }
    public void mostrarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }
        for (Usuario u : usuarios.values()) {
            System.out.println(u);
        }
    }
}