import java.util.List;

public class Viaje{
    private String id;
    private Usuario usuario;
    private Conductor conductor;
    private Ubicacion origen;
    private Ubicacion destino;
    private List<String> ruta;
    private int distancia;
    private String estado;

    public Viaje(String id, Usuario usuario,Conductor conductor, Ubicacion origen, Ubicacion destino, List<String> ruta, int distancia, String estado){
        this.id = id.trim().toUpperCase();
        this.usuario = usuario;
        this.conductor = conductor;
        this.origen = origen;
        this.destino = destino;
        this.ruta = ruta;
        this.distancia = distancia;
        this.estado = estado.trim().toUpperCase();
    }
    public String getId(){return id;}
    public Usuario getUsuario(){return usuario;}
    public Conductor getConductor(){return conductor;}
    public Ubicacion getOrigen(){return origen;}
    public Ubicacion getDestino(){return destino;}
    public List<String> getRuta(){return ruta;}
    public int getDistancia(){return distancia;}
    public String getEstado(){return estado;}

    public void setId(String id) {this.id = id.trim().toUpperCase();}
    public void setUsuario(Usuario usuario){this.usuario = usuario;}
    public void setConductor(Conductor conductor) {this.conductor = conductor;}
    public void setOrigen(Ubicacion origen) {this.origen = origen;}
    public void setDestino(Ubicacion destino) {this.destino = destino;}
    public void setRuta(List<String> ruta) {this.ruta = ruta;}
    public void setDistancia(int distancia) {this.distancia = distancia;}
    public void setEstado(String estado) {this.estado = estado.trim().toUpperCase();}

    @Override
    public String toString() {
        return "----------------------------------------\n" +
                "Viaje ID:  " + id + "\n" +
                "Usuario:   " + usuario.getNombre() + "\n" +
                "Conductor: " + conductor.getNombre() + "\n" +
                "Origen:    " + origen + "\n" +
                "Destino:   " + destino + "\n" +
                "Ruta:      " + String.join(" -> ", ruta) + "\n" +
                "Distancia: " + distancia + " km\n" +
                "Estado:    " + estado + "\n" +
                "----------------------------------------";
    }
}