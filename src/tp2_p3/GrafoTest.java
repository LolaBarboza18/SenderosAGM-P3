package tp2_p3;

import static org.junit.Assert.*;


import org.junit.Before;
import org.junit.Test;

public class GrafoTest {
	
	private Grafo g;
	@Before
	public void setUp() {
		g = new Grafo(/*5*/);
		g.agregarEstacionSinCoordenada("e1");
		g.agregarEstacionSinCoordenada("e2");
		g.agregarEstacionSinCoordenada("e3");
		g.agregarEstacionSinCoordenada("e4");
		g.agregarEstacionSinCoordenada("e5");
		
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void agregarEstacionRepetidaTest() {
		g.agregarEstacionSinCoordenada("e1");	
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void conectarEstacionesInexistentesTest() {
		g.conectarEstaciones("e1", "e7", 10);	
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void conectarEstacionesIgualesTest() {
		g.conectarEstaciones("e1", "e1", 10);		
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void conectarEstacionesPesoNegtaivoTest() {
		g.conectarEstaciones("e1", "e2", -13);	
	}

	@Test
	public void existeSenderoTest() {
		g.conectarEstaciones("e1", "e2", 10);
		assertTrue(g.existeSendero("e1", "e2"));		
	}
	
	@Test
	public void noExisteSenderoTest() {
		g.conectarEstaciones("e1", "e2", 10);
		assertFalse(g.existeSendero("e1", "e4"));		
	}
	public void eliminarSenderoTest(){
		g.conectarEstaciones("e1", "e2", 10);
		g.conectarEstaciones("e1", "e4", 10);
		g.eliminarSendero("e1", "e2");
		assertFalse(g.existeSendero("e1", "e2"));
	}
	
		

}
