package tp2_p3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.PriorityQueue;

public class Prim {

	public static Grafo generarPrim(Grafo grafoOriginal) {
        int n = grafoOriginal.tamano();
        Grafo grafoPrim = new Grafo();

        // Agregar estaciones al nuevo grafo
        for (int i = 0; i < n; i++) {
            grafoPrim.agregarEstacionSinCoordenada(grafoOriginal.getNombreEstacion(i));
        }

        Set<String> visitados = new HashSet<>();
        PriorityQueue<Arista> aristasCandidatas = new PriorityQueue<>();  // cola de prioridad

        // empieza desde la estación 0
        String estacionInicial = grafoOriginal.getNombreEstacion(0);
        visitados.add(estacionInicial);

        // Agregamos las aristas desde la primer estacion
        for (int vecino : grafoOriginal.vecinos(estacionInicial)) {
            String estacionVecina = grafoOriginal.getNombreEstacion(vecino);
            Arista a = new Arista(estacionInicial, estacionVecina);
            a.agregarPeso(grafoOriginal.getImpacto(estacionInicial, estacionVecina));
            aristasCandidatas.add(a);  // agregamos a la cola de prioridad
        }

        while (visitados.size() < n && !aristasCandidatas.isEmpty()) {
            Arista menor = aristasCandidatas.poll();  // saca la arista de menor peso eficientemente

            List<String> estaciones = new ArrayList<>(menor.darEstaciones());
            String u = estaciones.get(0);
            String v = estaciones.get(1);

            String nuevaEstacion = visitados.contains(u) ? v : u;

            if (visitados.contains(nuevaEstacion)) continue;

            grafoPrim.conectarEstaciones(u, v, menor.darPeso());
            visitados.add(nuevaEstacion);

            // Nuevas aristas desde la nueva estación
            for (int vecino : grafoOriginal.vecinos(nuevaEstacion)) {
                String vecinoNombre = grafoOriginal.getNombreEstacion(vecino);
                if (!visitados.contains(vecinoNombre)) {
                    Arista nuevaArista = new Arista(nuevaEstacion, vecinoNombre);
                    nuevaArista.agregarPeso(grafoOriginal.getImpacto(nuevaEstacion, vecinoNombre));
                    aristasCandidatas.add(nuevaArista);  // se agrega a la cola
                }
            }
        }

        return grafoPrim;
    }

  

  
}