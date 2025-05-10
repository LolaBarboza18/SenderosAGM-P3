package tp2_p3;

import java.util.HashSet;

public class Arista implements Comparable <Arista>{
	private HashSet<String> estaciones;
	private Integer peso;
	
	public Arista (String e1, String e2)
	{
		estaciones = new HashSet<>();
		estaciones.add(e1);
		estaciones.add(e2);
	}


	public HashSet<String> darEstaciones ()
	{
		HashSet<String> estacionesPropias = new HashSet<>();
		for (String est : this.estaciones) {
			estacionesPropias.add(est);
		}
		return estacionesPropias;
		
	}
//	public void darPeso (int p)
//	{
//		this.peso = p;
//	}
	
	public boolean equals(Arista otra) 
	{ 
		if (otra != null) {
			HashSet<String> estacionesPropias = darEstaciones();
			return estacionesPropias.equals(otra.darEstaciones());	
		}
		return false;

	}
	
	
	@Override
	public int hashCode() {
	    return estaciones.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true; // Si son el mismo objeto en memoria
	    if (obj == null || getClass() != obj.getClass()) return false; // Verifica tipo de objeto
	    Arista otra = (Arista) obj;
	    return this.estaciones.equals(otra.estaciones); // Compara los conjuntos de estaciones
	}
	
	@Override
	public int compareTo(Arista otra) {
        if (this.peso < otra.darPeso()) {
            return -1; 
        } else if (this.peso > otra.darPeso()) {
            return 1; 
        } else {
            return 0;
        }
	}


	public int darPeso() {
		return this.peso;		
	}
	
	public void agregarPeso(int p)
	{
		this.peso= p;
	}


	

}
