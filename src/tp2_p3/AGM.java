package tp2_p3;

import java.util.ArrayList;

public class AGM {

	private Grafo agm;
	
	public AGM () {
		this.agm = new Grafo ();
	}
	
	public void construirAGMKruscal(Grafo original)
	{
		this.agm= Kruskal.generarAGM(original);
	}
	
	public void construirAGMPrim(Grafo original)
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
	public Grafo devolverAGM()
	{
		return this.agm;
	}
}
