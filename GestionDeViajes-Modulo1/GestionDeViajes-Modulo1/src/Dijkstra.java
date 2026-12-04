import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Dijkstra {
    public static class Resultado {
        private final boolean existeRuta;
        private final int distanciaTotal;
        private final List<String> ruta;

        public Resultado(boolean existeRuta, int distanciaTotal, List<String> ruta) {
            this.existeRuta = existeRuta;
            this.distanciaTotal = distanciaTotal;
            this.ruta = ruta;
        }
        public boolean existeRuta()      { return existeRuta; }
        public int getDistanciaTotal()   { return distanciaTotal; }
        public List<String> getRuta()    { return ruta; }
    }

    private static final int INFINITO = Integer.MAX_VALUE;

    public static Resultado calcularRuta(Mapa mapa, String origen, String destino) {
        origen = origen.trim().toUpperCase();
        destino = destino.trim().toUpperCase();

        if (!mapa.ExisteUbicacion(origen) || !mapa.ExisteUbicacion(destino)) {
            return new Resultado(false, 0, new ArrayList<>());
        }

        HashMap<String, List<Arista>> grafo = mapa.getAdyacencia();
        HashMap<String, Integer> distancia = new HashMap<>();
        HashMap<String, String> padre = new HashMap<>();
        Set<String> visitados = new HashSet<>();

        for (String id : mapa.getUbicaciones().keySet()) {
            distancia.put(id, INFINITO);
            padre.put(id, null);
        }

        distancia.put(origen, 0);

        while (visitados.size() < distancia.size()) {
            String actual = null;
            int menor = INFINITO;
            for (String id : distancia.keySet()) {
                if (!visitados.contains(id) && distancia.get(id) < menor) {
                    menor = distancia.get(id);
                    actual = id;
                }
            }

            if (actual == null) break;

            visitados.add(actual);
            if (actual.equals(destino)) break;

            for (Arista arista : grafo.get(actual)) {
                String vecino = arista.getDestino();
                if (visitados.contains(vecino) || arista.getDistancia() < 0) continue;

                int nueva = distancia.get(actual) + arista.getDistancia();
                if (nueva < distancia.get(vecino)) {
                    distancia.put(vecino, nueva);
                    padre.put(vecino, actual);
                }
            }
        }

        if (distancia.get(destino) == INFINITO) {
            return new Resultado(false, 0, new ArrayList<>());
        }

        List<String> ruta = new ArrayList<>();
        for (String nodo = destino; nodo != null; nodo = padre.get(nodo)) {
            ruta.add(nodo);
        }
        Collections.reverse(ruta);
        return new Resultado(true, distancia.get(destino), ruta);
    }

    public static void mostrarRuta(Mapa mapa, String origen, String destino) {
        Resultado r = calcularRuta(mapa, origen, destino);
        if (!mapa.ExisteUbicacion(origen) || !mapa.ExisteUbicacion(destino)) {
            System.out.println("Origen o destino no existe en el mapa.");
            return;
        }
        if (!r.existeRuta()) {
            System.out.println("No hay ruta disponible entre " + origen.toUpperCase()
                    + " y " + destino.toUpperCase() + ".");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < r.getRuta().size(); i++) {
            String id = r.getRuta().get(i);
            sb.append(id).append(" (").append(mapa.getUbicaciones().get(id).getNombre()).append(")");
            if (i < r.getRuta().size() - 1) sb.append(" -> ");
        }
        System.out.println("Ruta más corta: " + sb);
        System.out.println("Distancia total: " + r.getDistanciaTotal() + " km");
    }
}
