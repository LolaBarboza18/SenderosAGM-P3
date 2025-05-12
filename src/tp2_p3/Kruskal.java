package tp2_p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class Kruskal {

    public static Grafo generarAGM(Grafo original) {
        int n = original.tamano();
        Grafo agm = new Grafo();
        
        for (int i = 0; i < original.tamano(); i++) {
            agm.agregarEstacionSinCoordenada(original.getNombreEstacion(i));
            
        }
        
        UnionFind uf = new UnionFind(n);
              
        int aristasAgregadas = 0;
        
        ArrayList<Arista> aristas = original.listadoAristas();

        Collections.sort(aristas);
        
        for (Arista ar : aristas) {
        	
        	if (aristasAgregadas >= n - 1) break;
        	
        	ArrayList<String> estaciones = new ArrayList<>(ar.darEstaciones());
            int u = original.posicionEstacion(estaciones.get(0));
            int v = original.posicionEstacion(estaciones.get(1));

            if (!uf.find(u, v)) {
                agm.conectarEstaciones(estaciones.get(0), estaciones.get(1), ar.darPeso());
                uf.union(u, v);
                aristasAgregadas++;
            }
			
		}
        if (aristasAgregadas < n - 1) {
            throw new IllegalArgumentException("El grafo ingresado no es conexo");
        }
        return agm;
        
    }

}




