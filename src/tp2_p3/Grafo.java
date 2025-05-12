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
	private  ArrayList <String>  ListaEstaciones;
	private  ArrayList <Coordinate>  coordenadaEstaciones;
	private ArrayList <Observer> observers;
	private ArrayList <Arista> senderos;	


	
	public Grafo ()
	{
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

	public void conectarEstaciones(String estacion1, String estacion2, int peso) 
	{
		int arista1, arista2;
		existeEstacion(estacion1);
		existeEstacion(estacion2);
		verificarEstacionesDistintas(estacion1, estacion2);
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
			verificarEstacionesDistintas(estacion1, estacion2);
			if (existeSendero(estacion1, estacion2)) {
				int posicion = darSendero(estacion1, estacion2);
				senderos.remove(posicion);				
			}
	}
	 	
	public int tamano()
	{
		return ListaEstaciones.size();
	}
	
	public void existeEstacion(String estacion)
	{
		int posicion = ListaEstaciones.indexOf(estacion);
		if (posicion == -1) {
			throw new IllegalArgumentException("La estación ingresada es invalida");
	    }
	}
			
	public boolean existeSendero(String estacion1, String estacion2)
	{
		Arista nueva = new Arista(estacion1, estacion2);
		return this.senderos.contains(nueva);
	}	
	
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
	
	public int posicionEstacion(String estacion)
	{
		int posicion = ListaEstaciones.indexOf(estacion);

        return posicion;
        
	}
	
	public int getImpacto(String estacion1, String estacion2) {
	    for (Arista a : senderos) {
	        if (a.contieneEstaciones(estacion1, estacion2)) {
	            return a.darPeso(); 
	        }
	    }
	    throw new IllegalArgumentException("No existe un sendero entre " + estacion1 + " y " + estacion2);
	}

	public String getNombreEstacion(int i) {
	    return ListaEstaciones.get(i);
	}
	
	public Coordinate getCoordenada(int i) {
	    return coordenadaEstaciones.get(i);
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
	                System.out.println(est1 + " <--> " + est2 + " (impacto: " + peso + ")");
	            }
	        }
	    }
	}
	
	private void avisarObserver() {
		   for (Observer obs : observers) {
			   obs.actualizar(this);	
		}
	}
	
	private int darSendero(String estacion1, String estacion2)
	{
		Arista nueva = new Arista(estacion1, estacion2);
		return senderos.indexOf(nueva);
	}
	
	private void estacionesRepetidas(String es)
	{
		int posicion = ListaEstaciones.indexOf(es);
		if (posicion != -1) {
			throw new IllegalArgumentException("No se permite ingresar estaciones repetidas");
		}
	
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
	
}