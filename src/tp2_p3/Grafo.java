package tp2_p3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.openstreetmap.gui.jmapviewer.Coordinate;

import tp2_p3.Observer;

public class Grafo
{
	// Representamos el grafo por su matriz de adyacencia
//	private boolean[][] aristasSenderos;
	private  ArrayList <String>  ListaEstaciones;
	private  ArrayList <Coordinate>  coordenadaEstaciones;
//	private Integer [][] impacto;
	private ArrayList <Observer> observers;
	private ArrayList <Arista> senderos;	


	
	public Grafo (/*int estaciones*/)
	{
//		aristasSenderos = new boolean[estaciones][estaciones];
//		impacto = new Integer [estaciones][estaciones];
		ListaEstaciones = new ArrayList <String>();
		coordenadaEstaciones = new ArrayList <Coordinate>();
		senderos = new ArrayList <Arista>();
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
	//CUANDO ELIMINE LA MATRIZ DE ARISTAS, CAMBIAR EL METODO POR VERIFICAR EXISTE ESTACION
		//COMBINAR POSICION ESTACION Y VERIFICAR POSICION ESTACION
//		arista1= posicionEstacion(estacion1);
//		arista2= posicionEstacion(estacion2);
		existeEstacion(estacion1);
		existeEstacion(estacion2);
		verificarEstacionesDistintas(estacion1, estacion2);
//		darPeso(arista1, arista2, peso);
//		agregarArista(arista1, arista2);
		verificarPeso(peso);
		if (existeSendero(estacion1, estacion2)) {
			int posicion = darSendero(estacion1, estacion2);
			senderos.get(posicion).agregarPeso(peso);
		}
		else {
		Arista nueva = new Arista(estacion1, estacion2);
		nueva.agregarPeso(peso);
		senderos.add(nueva);
		}
		avisarObserver();
	}
	
	 public void eliminarSendero(String estacion1, String estacion2) {
//			int arista1, arista2;
//			arista1= posicionEstacion(estacion1);
//			arista2= posicionEstacion(estacion2);
			verificarEstacionesDistintas(estacion1, estacion2);
//			eliminarArista(arista1, arista2);
			if (existeSendero(estacion1, estacion2)) {
				int posicion = darSendero(estacion1, estacion2);
				senderos.remove(posicion);				
			}
	 }
	 

	
	public int tamano()
	{
		return ListaEstaciones.size();
	}
	
	// LA NECESITAMOS???
	
	public Set<Integer> vecinos(String estacion)
	{
		existeEstacion(estacion);
		int i = posicionEstacion(estacion);
		
		Set<Integer> ret = new HashSet<Integer>();
		for(int j = 0; j < this.tamano(); ++j)
		{
			if( this.existeSendero(ListaEstaciones.get(i),ListaEstaciones.get(j)) )
				ret.add(j);
		}
		
		return ret;		
	}
	
	public void existeEstacion(String estacion)
	{
		int posicion = ListaEstaciones.indexOf(estacion);
		if (posicion == -1) {
			throw new IllegalArgumentException("La estación ingresada es invalida");
	    }
//		return ListaEstaciones.contains(estacion);
	}
	

	
	private void estacionesRepetidas(String es)
	{
		int posicion = ListaEstaciones.indexOf(es);
		if (posicion != -1) {
			throw new IllegalArgumentException("No se permite ingresar estaciones repetidas");
		}
	
	}
	
	public int posicionEstacion(String estacion)
	{
		int posicion = ListaEstaciones.indexOf(estacion);
		//verificarPosicionEstacion(posicion); 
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
	
	private void verificarPeso(int peso) {
		if (peso <= 0 || peso > 10) {
			 throw new IllegalArgumentException("No se pueden ingresar pesos negativos , 0 o mayores a 10");
		 }
	}
	

	
	public boolean existeSendero(String estacion1, String estacion2)
	{
		Arista nueva = new Arista(estacion1, estacion2);
		return this.senderos.contains(nueva);
	}
	
	private int darSendero(String estacion1, String estacion2)
	{
		Arista nueva = new Arista(estacion1, estacion2);
		return senderos.indexOf(nueva);
	}
	
	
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
	        	 String est1 = ListaEstaciones.get(i);
	             String est2 = ListaEstaciones.get(j);
	        	if (existeSendero(est1,est2)) {
	        		
	        	  int peso = getImpacto(est1,est2);
//	            if (aristasSenderos[i][j]) {
//	                String est1 = ListaEstaciones.get(i);
//	                String est2 = ListaEstaciones.get(j);
//	                Integer peso = impacto[i][j];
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
	
	public ArrayList <Arista> listadoAristas(){
		ArrayList <Arista> ListadoAristas = new ArrayList <Arista>();
		for (Arista ar : senderos) {
			ListadoAristas.add(ar);
		}
		return ListadoAristas;
	}
	
	////
	// para kruskal/prim nuevo
		// Devuelve el peso entre dos vertices Mejorado nofuncionaba bien
		public int getImpacto(String estacion1, String estacion2) {
		    for (Arista a : senderos) {
		        if (a.contieneEstaciones(estacion1, estacion2)) {
		            return a.darPeso(); // o el método correcto para obtener el peso
		        }
		    }
		    throw new IllegalArgumentException("No existe un sendero entre " + estacion1 + " y " + estacion2);
		}

		// nombre de la estación según el indice de la mat
		public String getNombreEstacion(int i) {
		    return ListaEstaciones.get(i);
		}
		////
	
///////Guardado en archivo.txt///////
	public void guardarEnArchivo (String nombreDeArchivo) {
		try (FileOutputStream fos = new FileOutputStream(nombreDeArchivo);
				OutputStreamWriter osw = new OutputStreamWriter(fos,StandardCharsets.UTF_8);
				BufferedWriter writer = new BufferedWriter(osw)){
			
			writer.write("ESTACIONES\n");
			for(int i = 0; i < ListaEstaciones.size(); i++) {
				String nombre = listadoEstaciones().get(i);
				Coordinate coord = coordenadaEstaciones.get(i);
				writer.write(nombre + ";" + coord.getLat() + ";" + coord.getLon() + "\n");
			} 
			
			writer.write("SENDEROS\n");
			for (Arista a : senderos) {
	            ArrayList<String> estaciones = new ArrayList<>(a.darEstaciones());
	            Collections.sort(estaciones);
	            writer.write(estaciones.get(0) + ";" + estaciones.get(1) + ";" + a.darPeso() + "\n");
	        }
//			fos.close();
//	        osw.close();
//	        writer.close();
			
		} catch (IOException e) {
			System.err.println("Error al guardar el archivo: " + e.getMessage());
		}
	} 
	
	public void cargarDesdeArchivo(String nombreDeArchivo) {
		try(FileInputStream  fis = new FileInputStream (nombreDeArchivo);
				InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
				BufferedReader reader = new BufferedReader(isr)){
			
			String linea;
			boolean leyendoEstaciones = false;
	        boolean leyendoSenderos = false;
	        
	        while ((linea = reader.readLine()) != null) {
	        	if (linea.equals("ESTACIONES")) {
	        		leyendoEstaciones = true;
	        		leyendoSenderos = false;
	        		continue;
	        	}
	        	else if (linea.equals("SENDEROS")) {
	        		leyendoEstaciones = false;
	        		leyendoSenderos = true;
	        		continue;
	        	}
	        	
	        	if (leyendoEstaciones) {
	        		String[] partes = linea.split(";");
	        		String nombre = partes[0];
	        		double lat = Double.parseDouble(partes[1]);
	        		double lon = Double.parseDouble(partes[2]);
	        		this.agregarEstacion(nombre, new Coordinate(lat, lon));
	        	}
	        	else if (leyendoSenderos) {
	        		String[] partes = linea.split(";");
	        		String est1 = partes[0];
	        		String est2 = partes[1];
	        		int peso = Integer.parseInt(partes[2]);
	        		this.conectarEstaciones(est1, est2, peso);
	        	}
	        }
	        fis.close();
	        isr.close();
	        reader.close();
			
		}catch (IOException e) {
			System.err.println("Error al leer el archivo: " + e.getMessage());
		}
		avisarObserver();
		
	}
	
	
//	public boolean existeSendero(String i, String j)
//	{
//		int arista1, arista2;
//		arista1= verificarEstacion(i);
//		arista2= verificarEstacion(j);
////		verificarEstacionesDistintas(i, j);
//		return existeArista(arista1, arista2);
//			
//	}
	
//	private void verificarPosicionEstacion(int posicion) {
//	if (posicion == -1) {
//		throw new IllegalArgumentException("La estación ingresada es invalida");
//    }
//}

// private void darPeso (int i, int j, int peso)
//{
//
//	 if (peso <= 0 || peso > 10) {
//		 throw new IllegalArgumentException("No se pueden ingresar pesos negativos, 0 o mayores a 10.");
//	 }	 
//			impacto [i][j] = peso;
//			impacto [j][i] = peso;
//
//}
	
	
//	 private void agregarArista(int i, int j)
//	{
//		aristasSenderos[i][j] = true;
//		aristasSenderos[j][i] = true;
//	}



//	private void eliminarArista(int i, int j)
//	{
//		aristasSenderos[i][j] = false;
//		aristasSenderos[j][i] = false;
//	}

//	private boolean existeArista(int i, int j)
//	{
//		return aristasSenderos[i][j];
//	}
}