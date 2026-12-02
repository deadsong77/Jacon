import java.time.LocalDate;

public class Viaje {

    private String idViaje;
    private String origen;// correcion aqui
    private String destino;// recordando que seria verlo como datos/atributos
    // de un hashmap no como datos String
    private LocalDate fecha;
    private Double costo;

    public Viaje(String idViaje, String origen, String destino, LocalDate fecha, Double costo)
    {
        this.idViaje =idViaje;
        this.origen =origen;
        this.destino =destino;
        this.fecha =fecha;
        this.costo =costo;

    }
    @Override
    public String toString(){
        return String.format("Id Viaje: %s| -> %s | Fecha %s | Costo: $%.2f",
                idViaje, origen, destino, fecha, costo);
    }
}
