public class Ubicacion {
    private String id;
    private String nombre;

    public Ubicacion (String id, String nombre){
        this.id = id.trim().toUpperCase();
        this.nombre = nombre;
    }
    public String getId(){return id;}
    public String getNombre(){return nombre;}

    public void setId(String Id){this.id = id.trim().toUpperCase();}
    public void setNombre(String nombre) {this.nombre = nombre;}

    @Override
    public String toString(){
        return id + " - " + nombre;
    }
}
