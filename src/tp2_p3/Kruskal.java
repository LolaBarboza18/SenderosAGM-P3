package tp2_p3;

public class Kruskal {

    public static Grafo generarAGM(Grafo original, Grafo agm) {
        int n = original.tamano();
        
        UnionFind uf = new UnionFind(n);
              
        int aristasAgregadas = 0;
        while (aristasAgregadas < n - 1) {
            int minPeso = 11; 
            int u = -1, v = -1;

            // Buscar la arista de menor peso que no forme ciclo
            for (int i = 0; i < n; i++){
                for (int j = i + 1; j < n; j++){
                    if (original.existeSendero(agm.getNombreEstacion(i),agm.getNombreEstacion(j)) && !(uf.find(i,j)))
                    {
                        int peso = original.getImpacto(agm.getNombreEstacion(i),agm.getNombreEstacion(j));
                        if (peso < minPeso) {
                            minPeso = peso;
                            u = i;
                            v = j;
                        }
                    }
                }
            }

            // Si encontramos una arista válida, agregarla al AGM
            if (u != -1 && v != -1) {
                String est1 = original.getNombreEstacion(u);
                String est2 = original.getNombreEstacion(v);
                agm.conectarEstaciones(est1, est2, minPeso);
                uf.union(u, v);;
                aristasAgregadas++;
            } else {
            	throw new IllegalArgumentException("El grafo ingresado no es conexo");
            }
        }

        return agm;
    }




}
