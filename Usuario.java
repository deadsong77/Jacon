import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Usuario {
    private String id;
    private String nombre;
    private String telefono;
    private String correo;
    private List<Viaje> historialViajes;

    public Usuario(String id, String nombre, String telefono, String correo) {
        this.id = id ;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.historialViajes =new ArrayList<>();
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

    public void agregarViaje(Viaje viaje){ if (viaje != null ) {if(!historialViajes.contains(viaje)){
        historialViajes.add(viaje);
            }
        }
    }
    public List<Viaje> getHistorialViajes(){
        return historialViajes;
    }
    public Stack<Viaje> obtenerHistorialEnPila(){
        Stack<Viaje> pila = new Stack<>();
        for(int i=0;i< historialViajes.size();i++) {
            Viaje viaje = historialViajes.get(i);
                    if(viaje != null){pila.push(viaje);
                    }
        } return pila;
    }

    public void mostrarHistorial(){
        Stack<Viaje> pila = obtenerHistorialEnPila();
        System.out.println("===Historial de viajes de" + nombre + "(" +id+ ")===");
        if(pila.isEmpty()){
            System.out.println("Usuario no tiene viajes registrados");
            return;
        }
        while (!pila.isEmpty()){
            System.out.println(pila.pop());
        }
    }
    public int getCantidadViajes(){
        return historialViajes.size();
    }


    @Override
    public String toString() {
        return "----------------------------------------\n" +
                "ID:       " + id + "\n" +
                "Nombre:   " + nombre + "\n" +
                "Teléfono: " + telefono + "\n" +
                "Correo:   " + correo + "\n" +
                "----------------------------------------";
    }
}