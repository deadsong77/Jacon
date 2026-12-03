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
}
    /*public void BuscarConductor(String ID){
        for (Conductor conductor: Conductores){
            if (conductor.getID().equals(ID)){
                System.out.println("Conductor Encontrado");
            }
        }
        System.out.println("Conductor NO ENCONTRADO");
    }*/

