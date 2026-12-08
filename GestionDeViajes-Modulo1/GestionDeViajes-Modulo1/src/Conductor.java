public class Conductor {
    private String ID;
    private String Nombre;
    private String Telefono;
    private String Vehiculo;
    private String Placas;
    private String Estado;

    public Conductor(String ID, String Nombre, String Telefono, String Vehiculo, String Placas, String Estado) {
        this.ID = ID.trim().toUpperCase();
        this.Nombre = Nombre;
        this.Telefono = Telefono;
        this.Vehiculo = Vehiculo;
        this.Placas = Placas.trim().toUpperCase();
        this.Estado = Estado.trim().toUpperCase();
    }

    public String getID() {return ID; }

    public String getNombre() {return Nombre; }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getTelefono() {return Telefono;}
    public void setTelefono(String telefono) {
        Telefono = telefono;
    }

    public String getVehiculo() {return Vehiculo;}
    public void setVehiculo(String vehiculo) {
        Vehiculo = vehiculo;
    }

    public String getPlacas() {return Placas;}
    public void setPlacas(String placas) {
        Placas = placas;
    }

    public String getEstado() {return Estado;}
    public void setEstado(String estado) {Estado = estado;}

    @Override
    public String toString() {
        return "----------------------------------------\n" +
                "ID:       " + ID + "\n" +
                "Nombre:   " + Nombre + "\n" +
                "Teléfono: " + Telefono + "\n" +
                "Vehículo: " + Vehiculo + " (" + Placas + ")\n" +
                "Estado:   " + Estado + "\n" +
                "----------------------------------------";
    }
}