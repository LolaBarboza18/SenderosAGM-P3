package tp2_p3;

public class UnionFind {
	
	private Integer [] padre;
	private Integer [] rango;
	
	public UnionFind(int largo) {
		this.padre = new Integer[largo];
		this.rango = new Integer[largo];
		
        for (int i = 0; i < padre.length; i++) {
            padre[i] = i;
        }
        for (int i = 0; i < rango.length; i++) {
            rango[i] = 1;
        }
        
	}
	
    public int raiz( int i) {
        if (padre[i] != i) {
            padre[i] = raiz(padre[i]); // Compresión de caminos
        }
        return padre[i];
    }
    
    
    public  boolean find (int i, int j) {
    	return raiz(i) == raiz(j);
    }
    
    public void union (int i, int j) {
    	int ri= raiz(i);
    	int rj= raiz(j);
        if (ri != rj) { // Solo unimos si están en diferentes conjuntos
            if (rango[ri] < rango[rj]) {
                padre[ri] = rj;
            } else if (rango[ri] > rango[rj]) {
                padre[rj] = ri;
            } else {
                padre[rj] = ri;
                rango[ri]++;
            }
        }
    }

}
