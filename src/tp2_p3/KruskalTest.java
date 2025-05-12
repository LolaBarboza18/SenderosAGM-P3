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

    private Grafo clonarVertices(Grafo original) {
        // Kruskal.generarAGM requiere 2 grafos entonces creo uno 'agm' que ya tenga las estaciones
        Grafo agm = new Grafo();
        for (String est : original.listadoEstaciones()) {
            agm.agregarEstacionSinCoordenada(est);
        }
        return agm;
    }

    @Test
    public void kruskalCon3Test() {
        Grafo g   = crearGrafoSimpleConTresEstaciones();
        Grafo agm = clonarVertices(g);

        Grafo resultado = Kruskal.generarAGM(g, agm);

        assertEquals("Cantidad de vértices debe mantenerse",
                     3, resultado.tamano());
        // En el AGM, deben elegirse las aristas de peso 3 y 4
        assertTrue(resultado.existeSendero("A", "C")); // peso 3
        assertTrue(resultado.existeSendero("B", "C")); // peso 4
        assertFalse(resultado.existeSendero("A", "B")); // peso 5 queda fuera
    }

    @Test
    public void noAgregaRamaTest() {
        // Grafo en forma de cadena A–B–C
        Grafo g   = new Grafo();
        g.agregarEstacionSinCoordenada("A");
        g.agregarEstacionSinCoordenada("B");
        g.agregarEstacionSinCoordenada("C");
        g.conectarEstaciones("A", "B", 1);
        g.conectarEstaciones("B", "C", 2);

        Grafo agm = clonarVertices(g);
        Grafo resultado = Kruskal.generarAGM(g, agm);

        assertTrue(resultado.existeSendero("A", "B"));
        assertTrue(resultado.existeSendero("B", "C"));
        assertFalse(resultado.existeSendero("A", "C")); //No esta A–C
    }

    @Test
    public void aristasDeIgualPesoTest() {
        // Triángulo con todos los pesos iguales
        Grafo g   = new Grafo();
        g.agregarEstacionSinCoordenada("X");
        g.agregarEstacionSinCoordenada("Y");
        g.agregarEstacionSinCoordenada("Z");
        g.conectarEstaciones("X", "Y", 5);
        g.conectarEstaciones("Y", "Z", 5);
        g.conectarEstaciones("X", "Z", 5);

        Grafo agm = clonarVertices(g);
        Grafo resultado = Kruskal.generarAGM(g, agm);

        // Debe tener exactamente 2 aristas (n-1)
        List<Arista> aristas = resultado.listadoAristas();
        assertEquals(2, aristas.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void grafoDesconectadoTest() {
        // Dos componentes A–B y C–D
        Grafo g   = new Grafo();
        g.agregarEstacionSinCoordenada("A");
        g.agregarEstacionSinCoordenada("B");
        g.agregarEstacionSinCoordenada("C");
        g.agregarEstacionSinCoordenada("D");
        g.conectarEstaciones("A", "B", 1);
        g.conectarEstaciones("C", "D", 2);

        Grafo agm = clonarVertices(g);
        // Al no poder unir todos los nodos, debe lanzar excepción
        Kruskal.generarAGM(g, agm);
    }
    
}

