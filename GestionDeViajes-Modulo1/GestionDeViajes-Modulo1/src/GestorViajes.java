import java.util.ArrayList;
import java.util.List;

public class GestorViajes {
    private List<Viaje> viajes;
    private int id;

    public GestorViajes(){
        this.viajes = new ArrayList<>();
        this.id = 1;
    }

    public Viaje buscarViaje(String id){
        id = id.trim().toUpperCase();
        for (Viaje viaje : viajes){
            if (viaje.getId().equals(id)){
                return viaje;
            }
        }
        return null;
    }
    public void mostrarViaje(){
        if(viajes.isEmpty()){
            System.out.println("No hay viajes registrados");
            return;
        }
        for (Viaje viaje : viajes){
            System.out.println(viaje);
        }
    }
    public boolean registrarViaje(Usuario usuario, Conductor conductor, Ubicacion origen, Ubicacion destino, List<String> ruta, int distancia) {
        if (usuario == null || conductor == null || origen == null || destino == null) {
            return false;
        }
        if (origen.getId().equals(destino.getId()) || ruta == null || ruta.isEmpty()) {
            return false;
        }
        Viaje viaje = new Viaje("V" + (id++), usuario, conductor, origen, destino, ruta, distancia, "ASIGNADO");
        viajes.add(viaje);
        return true;
    }
    public boolean cambiarEstadoViaje(String id, String nEstado) {
        Viaje viaje = buscarViaje(id);
        if (viaje == null) {
            return false;
        }
        if (viaje.getEstado().equals("COMPLETADO") || viaje.getEstado().equals("CANCELADO")) {
            return false;
        }
        viaje.setEstado(nEstado);
        return true;
    }
}
