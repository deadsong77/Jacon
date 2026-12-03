import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

public class Mapa {
    private HashMap<String, Ubicacion> ubicaciones;
    private HashMap<String, List<Arista>> adyacencia;

    public Mapa(){
        this.ubicaciones = new HashMap<>();
        this.adyacencia = new HashMap<>();
        cargardatos();
    }
    public boolean RegistrarUbicacion(String id, String nombre){
        id = id.trim().toUpperCase();
        if (ubicaciones.containsKey(id)){
            return false;
        }
        ubicaciones.put(id, new Ubicacion(id,nombre));
        adyacencia.put(id,new ArrayList<>());
        return true;
    }
    public boolean RegistrarConexion(String origen, String destino, int distancia){
        origen = origen.trim().toUpperCase();
        destino = destino.trim().toUpperCase();

        if (!ubicaciones.containsKey(origen) || !ubicaciones.containsKey(destino) || origen.equals(destino) || distancia < 0 ){
            return false;
        }

        adyacencia.get(origen).add(new Arista(destino,distancia));
        adyacencia.get(destino).add(new Arista(origen, distancia));
        return true;
    }
    private void cargardatos(){
        RegistrarUbicacion("A", "Centro");
        RegistrarUbicacion("B", "Hospital");
        RegistrarUbicacion("C", "Universidad");
        RegistrarUbicacion("D", "Aeropuerto");
        RegistrarUbicacion("E", "Parque");
        RegistrarUbicacion("F", "Terminal");
        RegistrarUbicacion("G", "Mercado");

        RegistrarConexion("A", "B",4);
        RegistrarConexion("A", "C",2);
        RegistrarConexion("B", "C",1);
        RegistrarConexion("B", "D",5);
        RegistrarConexion("C", "D",8);
        RegistrarConexion("C", "E",12);
        RegistrarConexion("D", "E",2);
        RegistrarConexion("D", "F",6);
        RegistrarConexion("E","F",3);
        RegistrarConexion("E","G",4);
        RegistrarConexion("F","G",1);

    }
    public void MostrarUbicaciones(){
        for (Ubicacion ubicacion : ubicaciones.values()){
            System.out.println(ubicacion);
        }
    }
    public void ConsultarConexiones(String id){
        id = id.trim().toUpperCase();
        if (!ubicaciones.containsKey(id)){
            System.out.println("No existe la ubicacion");
            return;
        }
        for (Arista arista : adyacencia.get(id)){
            System.out.println("->" + arista);
        }
    }
    public void MostrarMapaTexto(){
        for (String id : ubicaciones.keySet()){
            System.out.println(ubicaciones.get(id) + " -> " + adyacencia.get(id));
        }
    }
    public boolean ExisteUbicacion(String id){
        return ubicaciones.containsKey(id.trim().toUpperCase());
    }
    public HashMap<String, Ubicacion> getUbicaciones(){ return ubicaciones;}
    public HashMap<String, List<Arista>> getAdyacencia(){return adyacencia;}
}