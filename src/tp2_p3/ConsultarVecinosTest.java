package tp2_p3;

import static org.junit.Assert.*;

import java.util.HashSet;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

public class ConsultarVecinosTest
{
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
	public void estaciionInexistenteTest()
	{
		g.vecinos("e7");
	}

	@Test
	public void todosAisladosTest()
	{
		
		assertEquals(0, g.vecinos("e2").size());
	}
	
	@Test
	public void verticeUniversalTest()
	{
		g.conectarEstaciones("e1", "e2", 10);
		g.conectarEstaciones("e1", "e3", 10);
		g.conectarEstaciones("e1", "e4", 10);
		g.conectarEstaciones("e1", "e5", 10);


		Set<Integer> esperado = new HashSet<Integer>();
		esperado.add(1);
		esperado.add(2);
		esperado.add(3);
		esperado.add(4);
		assertEquals(esperado, g.vecinos("e1"));
	}
	
	@Test
	public void verticeNormalTest()
	{
		g.conectarEstaciones("e1", "e3", 10);
		g.conectarEstaciones("e2", "e3", 10);
		g.conectarEstaciones("e2", "e4", 10);
		
		Set<Integer> esperado = new HashSet<Integer>();
		esperado.add(0);
		esperado.add(1);
		assertEquals(esperado, g.vecinos("e3"));
	}
}
