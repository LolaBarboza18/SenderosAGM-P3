package tp2_p3;

import static org.junit.Assert.*;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

public class PrimTest {

    private Grafo grafo;

    @Before
    public void setUp() {
        grafo = new Grafo();
    }

    @Test
    public void unSoloNodoTest() {
        grafo.agregarEstacionSinCoordenada("A");
        Grafo resultado = Prim.generarPrim(grafo);
        // Debe conservar la única estación y no agregar aristas
        assertEquals(1, resultado.tamano());

    }

    @Test
    public void dosNodosSinConexionTest() {
        grafo.agregarEstacionSinCoordenada("A");
        grafo.agregarEstacionSinCoordenada("B");
        Grafo resultado = Prim.generarPrim(grafo);
        // Aunque haya dos estaciones, sin conexión no genera aristas
        assertEquals(2, resultado.tamano());
    }

    @Test
    public void dosNodosConConexionTest() {
        grafo.agregarEstacionSinCoordenada("A");
        grafo.agregarEstacionSinCoordenada("B");
        grafo.conectarEstaciones("A", "B", 5);

        Grafo resultado = Prim.generarPrim(grafo);
        // Debe aparecer exactamente la arista A–B con peso 5
        List<Arista> aristas = resultado.listadoAristas();
        assertEquals("Debe obtenerse 1 arista", 1, aristas.size());
        Arista a = aristas.get(0);
        assertTrue(a.contieneEstaciones("A", "B"));
        assertEquals(5, a.darPeso());
    }

    @Test
    public void tresNodosNoConexoTest() {
        // A–B conectados y C aislado
        grafo.agregarEstacionSinCoordenada("A");
        grafo.agregarEstacionSinCoordenada("B");
        grafo.agregarEstacionSinCoordenada("C");
        grafo.conectarEstaciones("A", "B", 3);

        Grafo resultado = Prim.generarPrim(grafo);
        // Sólo se puede cubrir la componente {A,B}, C queda fuera
        List<Arista> aristas = resultado.listadoAristas();
        assertEquals(1, aristas.size());
        assertTrue(aristas.get(0).contieneEstaciones("A", "B"));
    }
}
