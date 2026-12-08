import java.util.*;
import java.util.List;

public class GestorConductor {
    private List<Conductor> Conductores;
    private Queue<Conductor> ColaEspera;
    private int cId;

    public GestorConductor() {
        this.Conductores = new ArrayList<>();
        this.ColaEspera = new LinkedList<>();
        this.cId = 1;
    }

    public Conductor RegistrarConductor(String Nombre, String Telefono, String Vehiculo, String Placas) {
        Conductor conductor = new Conductor("C" + (cId++), Nombre, Telefono, Vehiculo, Placas, "DESCONECTADO");
        Conductores.add(conductor);
        return conductor;
    }

    public void MostrarConductor() {
        for (Conductor conductor : Conductores) {
            System.out.println(conductor);
        }
    }

    public Conductor BuscarConductor(String ID) {
        if (ID == null) return null;
        ID = ID.trim().toUpperCase();
        for (Conductor conductor : Conductores){
            if (conductor.getID().equals(ID)){
                return conductor;
            }
        }
        return null;
    }

    public void ConectarConductor(String ID) {
        Conductor conductor = BuscarConductor(ID);
        if (conductor == null) {
            System.out.println("Conductor no encontrado.");
            return;
        }
        if (!conductor.getEstado().equals("DESCONECTADO")) {
            System.out.println("El conductor ya está conectado o en viaje.");
            return;
        }
        conductor.setEstado("CONECTADO");
        ColaEspera.offer(conductor);
        System.out.println("Conductor conectado correctamente.");
    }

    public void DesconectarConductor(String ID) {
        Conductor conductor = BuscarConductor(ID);
        if (conductor == null) {
            System.out.println("Conductor no encontrado.");
            return;
        }
        if (conductor.getEstado().equals("OCUPADO")) {
            System.out.println("No se puede desconectar mientras tiene un viaje activo.");
            return;
        }
        conductor.setEstado("DESCONECTADO");
        ColaEspera.remove(conductor);
        System.out.println("Conductor desconectado.");
    }
    public Conductor AsignarConductor() {
        Conductor disponible = ColaEspera.poll();
        if (disponible != null) {
            disponible.setEstado("OCUPADO");
        }
        return disponible;
    }

    public void LiberarConductor(Conductor conductor) {
        if (conductor != null && conductor.getEstado().equals("OCUPADO")) {
            conductor.setEstado("CONECTADO");
            ColaEspera.offer(conductor);
        }
    }
}

