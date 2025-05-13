package tp2_p3;

import java.util.ArrayList;

public class AGM {

	private Grafo agm;
	private ArrayList <Observer> observers;
	
	public AGM () {
		this.agm = new Grafo ();
		observers = new ArrayList <Observer>();
	}
	
	public void construirAGMKruskal(Grafo original)
	{
		this.agm= Kruskal.generarAGM(original);
		avisarObserver();
	}
	
	public void construirAGMPrim(Grafo original)
	{
		this.agm= Prim.generarPrim(original);
		avisarObserver();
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
	
	public void agregarObserver(Observer obs)
	{
	   this.observers.add(obs);
    }
	
	private void avisarObserver() {
		   for (Observer obs : observers) {
			   obs.actualizar(agm);	
		}
	}
}
