import java.awt.*;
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
        return conductor;
    }

    public void MostrarConductor() {
        for (Conductor conductor : Conductores) {
            System.out.println(conductor);
        }
    }

    public void BuscarConductor(String ID) {
        ID = ID.trim().toUpperCase();
        for (Conductor conductor : Conductores){
            if (conductor.getID().equals(ID)){
                return;
            }
        }
    }

    public void ConectarConductor(String ID){
        for (Conductor conductor : Conductores){
            if (conductor.getID().equals(ID)){
                conductor.setEstado("CONECTADO");

                System.out.println("Conductor conectado Correctamente");
                ColaEspera.add(conductor);
                return;
            }
        }
        System.out.println("Conductro no Encontrado");
    }

    public void DesconectarConductor(String ID){
        for (Conductor conductor : Conductores){
            if(conductor.getID().equals(ID)){
                conductor.setEstado("DESCONECTADO");

                System.out.println("Conductor Desconectado");
                return;
            }
        }
        System.out.println("Conductor no Encontrado");
    }
}

