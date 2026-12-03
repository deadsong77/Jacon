public class Arista {
    private String destino;
    private int distancia;

    public Arista(String destino, int distancia){
        this.destino = destino.trim().toUpperCase();
        this.distancia = distancia;
    }
    public String getDestino(){return destino;}
    public int getDistancia(){return distancia;}

    public void setDestino(String destino){this.destino = destino.trim().toUpperCase();}
    public void setDistancia(int distancia){this.distancia = distancia;}

    @Override
    public String toString(){
        return destino +  " (" + distancia + " km)";
    }
}
