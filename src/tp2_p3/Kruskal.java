package tp2_p3;

public class Kruskal {

    public static Grafo generarAGM(Grafo original) {
        int n = original.tamano();
        Grafo agm = new Grafo(n);
        // Inicializar conjuntos disjuntos
        int[] padre = new int[n];
        for (int i = 0; i < n; i++) {
            padre[i] = i;
        }
        

        // Copiar los nombres de estaciones
        for (int i = 0; i < n; i++) {
            agm.agregarEstacionSinCoordenada(original.getNombreEstacion(i));
        }

        
        
        int aristasAgregadas = 0;
        while (aristasAgregadas < n - 1) {
            int minPeso = 11; //10 es el maximo de peso 11 si o si lo remplaza
            int u = -1, v = -1;

            // Buscar la arista de menor peso que no forme ciclo
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (original.existeSendero(i, j) && encontrar(padre, i) != encontrar(padre, j)) {
                        int peso = original.getImpacto(i, j);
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
                unir(padre, encontrar(padre, u), encontrar(padre, v));
                aristasAgregadas++;
            } else {
                break; // Grafo no conexo (partes aisladas)
            }
        }

        return agm;
    }

    private static int encontrar(int[] padre, int i) {
        if (padre[i] != i)
            padre[i] = encontrar(padre, padre[i]);
        return padre[i];
    }

    private static void unir(int[] padre, int a, int b) {
        padre[a] = b;
    }
    
    
    
    //Ver como funca
    public static void main(String[] args) {
    	Grafo original = new Grafo(5);

        original.agregarEstacionSinCoordenada("A");
        original.agregarEstacionSinCoordenada("B");
        original.agregarEstacionSinCoordenada("C");
        original.agregarEstacionSinCoordenada("D");
        original.agregarEstacionSinCoordenada("E");

        original.conectarEstaciones("A", "B", 4);
        original.conectarEstaciones("A", "C", 1);
        original.conectarEstaciones("B", "C", 3);
        original.conectarEstaciones("B", "D", 2);
        original.conectarEstaciones("C", "D", 5);
        original.conectarEstaciones("D", "E", 7);
        original.conectarEstaciones("C", "E", 8);
        
        original.mostrarSenderos();
        Grafo agm = Kruskal.generarAGM(original);

        System.out.println(" AGM (Kruskal)");
        agm.mostrarEstaciones();
        agm.mostrarSenderos();
        }


}
