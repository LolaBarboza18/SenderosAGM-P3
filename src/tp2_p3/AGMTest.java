package tp2_p3;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class AGMTest {

	@Test
	public void agmDeUnSoloNodoTest() {
		Grafo grafo = new Grafo(/*3*/);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		
		AGM arbol = new AGM(grafo);
		assertEquals(0, arbol.impactoTotal());
		assertTrue(arbol.conexiones().isEmpty());
	
	}
	
	@Test
	public void agmDosEstacionesUnSendero() {
		Grafo grafo = new Grafo(/*3*/);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
		grafo.conectarEstaciones("Estacion1", "Estacion2", 5);
		
		AGM arbol = new AGM(grafo);
		assertEquals(5, arbol.impactoTotal());
		assertEquals(1, arbol.conexiones().size());
	}
	
	@Test
	public void todosLosNodosConectados () {
		Grafo grafo = new Grafo(/*3*/);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
		grafo.agregarEstacionSinCoordenada("Estacion3");
		grafo.conectarEstaciones("Estacion1", "Estacion2", 5);
		grafo.conectarEstaciones("Estacion2", "Estacion3", 8);
		grafo.conectarEstaciones("Estacion1", "Estacion3", 2);
		
		AGM arbol = new AGM(grafo);
		ArrayList<Arista> estaciones = arbol.conexiones();
		
//		Set<String> estaciones = new HashSet<>();
//	    for (String[] conexion : arbol.conexiones()) {
//	        estaciones.add(conexion[0]);
//	        estaciones.add(conexion[1]);
//	    }
	    assertEquals(2, estaciones.size());
	}
	
	@Test
	public void agmConexionesNMenosUno () {
		Grafo grafo = new Grafo(/*3*/);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
		grafo.agregarEstacionSinCoordenada("Estacion3");
		grafo.conectarEstaciones("Estacion1", "Estacion2", 5);
		grafo.conectarEstaciones("Estacion2", "Estacion3", 8);
		grafo.conectarEstaciones("Estacion1", "Estacion3", 2);
		
		AGM arbol = new AGM(grafo);
		assertEquals(2, arbol.conexiones().size());
	}
	
	@Test
	public void agmImpactoTotalMinimo() {
		Grafo grafo = new Grafo(/*3*/);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
		grafo.agregarEstacionSinCoordenada("Estacion3");
		grafo.conectarEstaciones("Estacion1", "Estacion2", 8);
		grafo.conectarEstaciones("Estacion2", "Estacion3", 3);
		grafo.conectarEstaciones("Estacion1", "Estacion3", 1);
		
		AGM arbol = new AGM(grafo);
		assertEquals(4, arbol.impactoTotal());
	}
	
	@Test
	public void agmDeGrafoDesconectadoLanzaExcepcion() {
	    Grafo grafo = new Grafo(/*2*/);
	    grafo.agregarEstacionSinCoordenada("A");
	    grafo.agregarEstacionSinCoordenada("B");

	    assertThrows(IllegalArgumentException.class, () -> new AGM(grafo));
	}

}
