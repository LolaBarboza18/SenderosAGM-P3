package tp2_p3;

import java.util.ArrayList;

public class AGM {

	private Grafo agm;
	
	public AGM (Grafo original) {
		this.agm = new Grafo (/*original.tamano()*/);
        for (int i = 0; i < original.tamano(); i++) {
            agm.agregarEstacionSinCoordenada(original.getNombreEstacion(i));
            
        }
        construirAGMKruscal(original);
	}
	
	private void construirAGMKruscal(Grafo original)
	{
		this.agm= Kruskal.generarAGM(original, agm);
	}
	
	//No se Pueden dos constructores pero este es el PRIM
//	public AGM (Grafo original) {
//		this.agm = new Grafo (/*original.tamano()*/);
//        for (int i = 0; i < original.tamano(); i++) {
//            agm.agregarEstacionSinCoordenada(original.getNombreEstacion(i));
//            
//        }
//        construirAGMPrim(original);
//	}
	
	private void construirAGMPrim(Grafo original)
	{
		this.agm= Prim.generarPrim(original);
	}
	  public int impactoTotal() {
		  int total =0;
		  ArrayList<Arista> aristas = agm.listadoAristas();
		  for (Arista ar : aristas) {
			  total += ar.darPeso();
		  }
		  
	  return total;
		}
		

	  public ArrayList<Arista> conexiones(){
	  ArrayList<Arista> lista = agm.listadoAristas();
	  
	  return lista;
		}

	
	
	
	
    public static void main(String[] args) {
    	Grafo original = new Grafo(/*5*/);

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
        
        AGM prueba= new AGM(original);
       
        System.out.println(" AGM (Kruskal)");
        prueba.agm.mostrarEstaciones();
        prueba.agm.mostrarSenderos();
        }
}
