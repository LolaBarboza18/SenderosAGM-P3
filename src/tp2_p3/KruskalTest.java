package tp2_p3;

import static org.junit.Assert.*;
import java.util.List;
import org.junit.Test;

public class KruskalTest {

    private Grafo crearGrafoSimpleConTresEstaciones() {
        Grafo g = new Grafo();
        g.agregarEstacionSinCoordenada("A");
        g.agregarEstacionSinCoordenada("B");
        g.agregarEstacionSinCoordenada("C");
        g.conectarEstaciones("A", "B", 5);
        g.conectarEstaciones("A", "C", 3);
        g.conectarEstaciones("B", "C", 4);
        return g;
    }


    @Test
    public void kruskalCon3Test() {
        Grafo g   = crearGrafoSimpleConTresEstaciones();


        Grafo resultado = Kruskal.generarAGM(g);

        assertEquals("Cantidad de vértices debe mantenerse",
                     3, resultado.tamano());

        assertTrue(resultado.existeSendero("A", "C")); 
        assertTrue(resultado.existeSendero("B", "C")); 
        assertFalse(resultado.existeSendero("A", "B")); 
    }

    @Test
    public void noAgregaRamaTest() {

        Grafo g   = new Grafo();
        g.agregarEstacionSinCoordenada("A");
        g.agregarEstacionSinCoordenada("B");
        g.agregarEstacionSinCoordenada("C");
        g.conectarEstaciones("A", "B", 1);
        g.conectarEstaciones("B", "C", 2);

        Grafo resultado = Kruskal.generarAGM(g);

        assertTrue(resultado.existeSendero("A", "B"));
        assertTrue(resultado.existeSendero("B", "C"));
        assertFalse(resultado.existeSendero("A", "C")); //No esta A–C
    }

    @Test
    public void aristasDeIgualPesoTest() {

        Grafo g   = new Grafo();
        g.agregarEstacionSinCoordenada("X");
        g.agregarEstacionSinCoordenada("Y");
        g.agregarEstacionSinCoordenada("Z");
        g.conectarEstaciones("X", "Y", 5);
        g.conectarEstaciones("Y", "Z", 5);
        g.conectarEstaciones("X", "Z", 5);

        Grafo resultado = Kruskal.generarAGM(g);

        List<Arista> aristas = resultado.listadoAristas();
        assertEquals(2, aristas.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void grafoDesconectadoTest() {

        Grafo g   = new Grafo();
        g.agregarEstacionSinCoordenada("A");
        g.agregarEstacionSinCoordenada("B");
        g.agregarEstacionSinCoordenada("C");
        g.agregarEstacionSinCoordenada("D");
        g.conectarEstaciones("A", "B", 1);
        g.conectarEstaciones("C", "D", 2);

        Kruskal.generarAGM(g);
    }
    
}

