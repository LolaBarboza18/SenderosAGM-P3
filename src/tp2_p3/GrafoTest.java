package tp2_p3;

//import static org.junit.Assert.assertThrows;
//import static org.junit.Assert.*;
//
//import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class GrafoTest {

	@Test
	public void test() {
		Grafo grafo = new Grafo(2);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
	}
	
	@Test
	public void agregarEstacionRepetidaTest() {
		Grafo grafo = new Grafo(2);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		
		 assertThrows(IllegalArgumentException.class, () -> {
			 grafo.agregarEstacionSinCoordenada("Estacion1");
		    });
	}
	@Test
	public void conectarEstacionesTest () {
		Grafo grafo = new Grafo(2);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
		
		grafo.conectarEstaciones("Estacion1", "Estacion2", 5);
		assertTrue(grafo.existeSendero("Estacion1", "Estacion2"));
	}
	
	@Test
	public void NodosConCiclos() {
		Grafo grafo = new Grafo(2);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		
		assertThrows(IllegalArgumentException.class, () -> {
			grafo.conectarEstaciones("Estacion1", "Estacion1", 5);
		});
	}
	
	@Test
	public void conecxionesNegativas() {
		Grafo grafo = new Grafo(2);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
		
		assertThrows(IllegalArgumentException.class, () -> {
			grafo.conectarEstaciones("Estacion1", "Estacion2", -5);
		});
	}
	
	@Test
	public void eliminarSendero () {
		Grafo grafo = new Grafo(2);
		grafo.agregarEstacionSinCoordenada("Estacion1");
		grafo.agregarEstacionSinCoordenada("Estacion2");
		grafo.conectarEstaciones("Estacion1", "Estacion2", 5);
		grafo.eliminarSendero("Estacion1", "Estacion2");
		
		assertFalse(grafo.existeSendero("Estacion1", "Estacion2"));
	}

}
