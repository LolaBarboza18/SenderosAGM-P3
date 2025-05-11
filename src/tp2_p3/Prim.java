package tp2_p3;

public class Prim {

//	public static Grafo aplicarPrim(Grafo grafoOriginal) {
//        int n = grafoOriginal.tamano();
//        boolean[] visitado = new boolean[n];
//        int[] minCosto = new int[n];         
//        int[] padre = new int[n];  // guarda desde que estacion se conecto la estacion actual         
//
//        // Inicializar
//        for (int i = 0; i < n; i++) {
//            minCosto[i] = 11;
//            padre[i] = -1;
//        }
//
//        minCosto[0] = 0; // Comenzamos desde el la primer arista
//
//        for (int i = 0; i < n - 1; i++) {
//            int estacionActual = -1;
//
//            // Buscar el aristas no visitado (del array diga false) con menor coste
//            for (int j = 0; j < n; j++) {
//                if (visitado[j] == false && (estacionActual  == -1 || minCosto[j] < minCosto[estacionActual])) {
//                	estacionActual  = j;
//                }
//            }
//
//            visitado[estacionActual] = true;
//
//            // Actualizar costos de los vecinos de u
//            for (int estacionVecina  : grafoOriginal.vecinos(grafoOriginal.getNombreEstacion(estacionActual))) {
//                int peso = grafoOriginal.getImpacto(estacionActual, estacionVecina);
//                if (visitado[estacionVecina ] == false && peso < minCosto[estacionVecina]) {
//                    minCosto[estacionVecina] = peso;
//                    padre[estacionVecina] = estacionActual;
//                }
//            }
//        }
//
//        // Crear grafo AGM para returnearlo 
//        //Poner las estaciones
//        Grafo grafoPrim = new Grafo(n);
//        for (int i = 0; i < n; i++) {
//            grafoPrim.agregarEstacionSinCoordenada(grafoOriginal.getNombreEstacion(i));
//        }
//
//        // Agregar el sendero del nuevo grafoAGM
//        for (int i = 1; i < n; i++) {
//            int desde = padre[i];
//            int hasta = i;
//            int peso = grafoOriginal.getImpacto(desde, hasta);
//
//            grafoPrim.conectarEstaciones(grafoOriginal.getNombreEstacion(desde),grafoOriginal.getNombreEstacion(hasta),peso);
//        }
//        return grafoPrim;
//    }

  
//ejemplo 	
//	public static void main(String[] args){
//    	Grafo grafo = new Grafo(5); 
//    	grafo.agregarEstacionSinCoordenada("A");
//    	grafo.agregarEstacionSinCoordenada("B");
//    	grafo.agregarEstacionSinCoordenada("C");
//    	grafo.agregarEstacionSinCoordenada("D");
//    	grafo.agregarEstacionSinCoordenada("E");
//
//    	grafo.conectarEstaciones("A", "B", 4);
//    	grafo.conectarEstaciones("A", "C", 8);
//    	grafo.conectarEstaciones("A", "D", 8);
//    	grafo.conectarEstaciones("A", "E", 8);
//    	grafo.conectarEstaciones("B", "C", 1);
//    	grafo.conectarEstaciones("B", "D", 5);
//    	grafo.conectarEstaciones("C", "D", 8);
//    	grafo.conectarEstaciones("C", "E", 10);
//    	grafo.conectarEstaciones("D", "E", 2);
//
//    	Grafo mst = Prim.aplicarPrim(grafo);
//    	System.out.println(mst);
//
//    	System.out.println(" AGM (Prim)");
//    	mst.mostrarEstaciones();
//    	mst.mostrarSenderos();
//
//    	System.out.println(grafo.tamano());
//    	System.out.println(mst.tamano());
//    }
  
}
