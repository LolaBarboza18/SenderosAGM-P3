package tp2_p3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Grafo
{
	// Representamos el grafo por su matriz de adyacencia
	private boolean[][] senderos;
	private  ArrayList <String>  ListaEstaciones;
	private int [][] impacto;
	

	public Grafo( ArrayList <String> estaciones)
	
	{
		ListaEstaciones = estaciones;
		senderos = new boolean[estaciones.size()][estaciones.size()];
		impacto = new int [estaciones.size()][estaciones.size()];
	}
	public void conectarEstaciones(String estacion1, String estacion2, int peso) 
	{
		int arista1, arista2;
		arista1= verificarEstacion(estacion1);
		arista2= verificarEstacion(estacion2);
		conectarYdarPeso(arista1, arista2, peso);
	}
	
	private int verificarEstacion(String estacion)
	{
		int posicion = ListaEstaciones.indexOf(estacion);
		if (posicion != -1) {
			throw new IllegalArgumentException("La estación ingresada es invalida");
        } 
        return posicion;
        
	}

    private void estacionesDistintas(String e1, String e2)
    {
        if (e1.equals(e2)){
            throw new IllegalArgumentException("Se deben conectar estaciones distintas")
        }
    }
	
	
	private void conectarYdarPeso (int i, int j, int peso)
	{
		agregarArista(i, j);
		impacto [i][j] = peso;
		impacto [j][i] = peso;
	}
	
	
	// Agregado de aristas
	private void agregarArista(int i, int j)
	{
		verificarVertice(i);
		verificarVertice(j);
		verificarDistintos(i, j);

		senderos[i][j] = true;
		senderos[j][i] = true;
	}

	// Eliminacion de aristas
	public void eliminarArista(int i, int j)
	{
		verificarVertice(i);
		verificarVertice(j);
		verificarDistintos(i, j);

		senderos[i][j] = false;
		senderos[j][i] = false;
	}

	// Informa si existe la arista especificada
	public boolean existeArista(int i, int j)
	{
		verificarVertice(i);
		verificarVertice(j);
		verificarDistintos(i, j);

		return senderos[i][j];
	}

	// Cantidad de vertices
	public int tamano()
	{
		return senderos.length;
	}
	
	// Vecinos de un vertice
	public Set<Integer> vecinos(int i)
	{
		verificarVertice(i);
		
		Set<Integer> ret = new HashSet<Integer>();
		for(int j = 0; j < this.tamano(); ++j) if( i != j )
		{
			if( this.existeArista(i,j) )
				ret.add(j);
		}
		
		return ret;		
	}
	
	// Verifica que sea un vertice valido
	private void verificarVertice(int i)
	{
		if( i < 0 )
			throw new IllegalArgumentException("El vertice no puede ser negativo: " + i);
		
		if( i >= senderos.length )
			throw new IllegalArgumentException("Los vertices deben estar entre 0 y |V|-1: " + i);
	}

	// Verifica que i y j sean distintos
	private void verificarDistintos(int i, int j)
	{
		if( i == j )
			throw new IllegalArgumentException("No se permiten loops: (" + i + ", " + j + ")");
	}
}

