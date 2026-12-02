import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String id;
    private String nombre;
    private String telefono;
    private String correo;
    private List<Viaje> historialViajes;

    public Usuario(String id, String nombre, String telefono, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.historialViajes = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public List<Viaje> getHistorialViajes() {
        return historialViajes;
    }

    public void agregarViaje(Viaje viaje) {
        this.historialViajes.add(viaje);
    }

    public int getCantidadViajes() {
        return this.historialViajes.size();
    }

    @Override
    public String toString() {
        return "----------------------------------------\n" +
                "ID:       " + id + "\n" +
                "Nombre:   " + nombre + "\n" +
                "Teléfono: " + telefono + "\n" +
                "Correo:   " + correo + "\n" +
                "Viajes realizados: " + getCantidadViajes() + "\n" +
                "----------------------------------------";
    }
}