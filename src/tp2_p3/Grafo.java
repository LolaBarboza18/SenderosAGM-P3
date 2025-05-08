package tp2_p3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.openstreetmap.gui.jmapviewer.Coordinate;

import tp2_p3.Observer;

public class Grafo
{
	// Representamos el grafo por su matriz de adyacencia
	private boolean[][] aristasSenderos;
	private  ArrayList <String>  ListaEstaciones;
	private  ArrayList <Coordinate>  coordenadaEstaciones;
	private Integer [][] impacto;
	private ArrayList <Observer> observers;
	


	
	public Grafo (int estaciones)
	{
		aristasSenderos = new boolean[estaciones][estaciones];
		impacto = new Integer [estaciones][estaciones];
		ListaEstaciones = new ArrayList <String>();
		coordenadaEstaciones = new ArrayList <Coordinate>();
		observers = new ArrayList <Observer>();
	}
	
	public void agregarEstacion(String est , Coordinate coord)
	{
		estacionNula(est);
		estacionesRepetidas(est);
		ListaEstaciones.add(est);
		coordenadaEstaciones.add(coord);
		avisarObserver();
	}
	

	public void agregarEstacionSinCoordenada(String est)
	{
		estacionesRepetidas(est);
		ListaEstaciones.add(est);
	}
	
	public void agregarObserver(Observer obs)
	{
	   this.observers.add(obs);
    }
	   
	private void avisarObserver() {
		   for (Observer obs : observers) {
			   obs.actualizar(this);	
		}
	}

	public void conectarEstaciones(String estacion1, String estacion2, int peso) 
	{
		int arista1, arista2;
	
		arista1= verificarEstacion(estacion1);
		arista2= verificarEstacion(estacion2);
		verificarEstacionesDistintas(estacion1, estacion2);
		darPeso(arista1, arista2, peso);
		agregarArista(arista1, arista2);
		avisarObserver();
	}
	
	 public void eliminarSendero(String estacion1, String estacion2) {
			int arista1, arista2;
			arista1= verificarEstacion(estacion1);
			arista2= verificarEstacion(estacion2);
			verificarEstacionesDistintas(estacion1, estacion2);
			eliminarArista(arista1, arista2);
	 }
	 
	public boolean existeSendero(String i, String j)
	{
		int arista1, arista2;
		arista1= verificarEstacion(i);
		arista2= verificarEstacion(j);
//		verificarEstacionesDistintas(i, j);
		return existeArista(arista1, arista2);
			
	}
	
	public int tamano()
	{
		return aristasSenderos.length;
	}
	
	public Set<Integer> vecinos(String estacion)
	{
		int i = verificarEstacion(estacion);
		
		Set<Integer> ret = new HashSet<Integer>();
		for(int j = 0; j < this.tamano(); ++j) if( i != j )
		{
			if( this.existeArista(i,j) )
				ret.add(j);
		}
		
		return ret;		
	}
	
	public boolean existeEstacion(String estacion)
	{
		return ListaEstaciones.contains(estacion);
	}
	
	private void estacionesRepetidas(String es)
	{
		int posicion = ListaEstaciones.indexOf(es);
		if (posicion != -1) {
			throw new IllegalArgumentException("No se permite ingresar estaciones repetidas");
		}
	
	}
	
	private int verificarEstacion(String estacion)
	{
		int posicion = ListaEstaciones.indexOf(estacion);
		verificarPosicion(posicion); 
        return posicion;
        
	}
	
	private void estacionNula(String est) {
		if(est == null || est.isEmpty()) {
			throw new IllegalArgumentException("No se ingresó un nombre.");
		}
	}
	
	private void verificarEstacionesDistintas(String i, String j)
	{
		if( i.equals(j) )
			throw new IllegalArgumentException("No se permiten loops: (" + i + ", " + j + ")");
	}
	


	private void verificarPosicion(int posicion) {
		if (posicion == -1) {
			throw new IllegalArgumentException("La estación ingresada es invalida");
        }
	}
	
	 private void darPeso (int i, int j, int peso)
	{

		 if (peso <= 0 || peso > 10) {
			 throw new IllegalArgumentException("No se pueden ingresar pesos negativos, 0 o mayores a 10.");
		 }	 
				impacto [i][j] = peso;
				impacto [j][i] = peso;
	
	}

	private void verificarPeso(int peso) {
		if (peso <= 0) {
			 throw new IllegalArgumentException("No se pueden ingresar pesos negativos o 0");
		 }
	}
	
	 private void agregarArista(int i, int j)
	{
		aristasSenderos[i][j] = true;
		aristasSenderos[j][i] = true;
	}



	private void eliminarArista(int i, int j)
	{
		aristasSenderos[i][j] = false;
		aristasSenderos[j][i] = false;
	}

	private boolean existeArista(int i, int j)
	{
		return aristasSenderos[i][j];
	}
	
	// acá agregué estos temporales para que muestre todo impreso en consola 
	
	public void mostrarEstaciones() {
	    System.out.println("estaciones:");
	    for (String est : ListaEstaciones) {
	        System.out.println("- " + est);
	    }
	}
	
	public void mostrarSenderos() {
	    System.out.println("senderos:");
	    for (int i = 0; i < ListaEstaciones.size(); i++) {
	        for (int j = i + 1; j < ListaEstaciones.size(); j++) {
	            if (aristasSenderos[i][j]) {
	                String est1 = ListaEstaciones.get(i);
	                String est2 = ListaEstaciones.get(j);
	                Integer peso = impacto[i][j];
	                System.out.println(est1 + " <--> " + est2 + " (impacto: " + peso + ")");
	            }
	        }
	    }
	}
	
	public ArrayList <String> listadoEstaciones(){
		ArrayList <String> ListadoEstaciones = new ArrayList <String>();
		for (String est : ListaEstaciones) {
			ListadoEstaciones.add(est);
		}
		return ListadoEstaciones;
	}
	
	public ArrayList <Coordinate> listadoCoordenadas(){
		ArrayList <Coordinate> ListadoCoordenadas = new ArrayList <Coordinate>();
		for (Coordinate coord : coordenadaEstaciones) {
			ListadoCoordenadas.add(coord);
		}
		return ListadoCoordenadas;
	}
	
	////
	// para kruskal si hay sendero
	public boolean existeSendero(int i, int j) {
	    return aristasSenderos[i][j];
	}
	// Devuelve el peso entre dos vertices
	public int getImpacto(int i, int j) {
	    return impacto[i][j];
	}
	// nombre de la estación según el indice de la mat
	public String getNombreEstacion(int i) {
	    return ListaEstaciones.get(i);
	}
	////
	////
	
	
}