package tp2_p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class Kruskal {

    public static Grafo generarAGM(Grafo original, Grafo agm) {
        int n = original.tamano();
        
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
        
//        
//        while (aristasAgregadas < n - 1) {
//            int minPeso = 11; 
//            int u = -1, v = -1;
//            
//            // Buscar la arista de menor peso que no forme ciclo
//            for (int i = 0; i < n; i++){
//                for (int j = i + 1; j < n; j++){
//                    if (original.existeSendero(agm.getNombreEstacion(i),agm.getNombreEstacion(j)) && !(uf.find(i,j)))
//                    {
//                        int peso = original.getImpacto(agm.getNombreEstacion(i),agm.getNombreEstacion(j));
//                        if (peso < minPeso) {
//                            minPeso = peso;
//                            u = i;
//                            v = j;
//                        }
//                    }
//                }
//            }
//
//            // Si encontramos una arista válida, agregarla al AGM
//            if (u != -1 && v != -1) {
//                String est1 = original.getNombreEstacion(u);
//                String est2 = original.getNombreEstacion(v);
//                agm.conectarEstaciones(est1, est2, minPeso);
//                uf.union(u, v);;
//                aristasAgregadas++;
//            } else {
//            	throw new IllegalArgumentException("El grafo ingresado no es conexo");
//            }
//        }
//
//        return agm;
//    }



