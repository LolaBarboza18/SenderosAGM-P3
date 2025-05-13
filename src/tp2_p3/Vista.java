package tp2_p3;


import javax.swing.*;

import java.awt.*;
import java.util.ArrayList;

public class Vista {

	private JFrame frame;
	private Mapa mapa;
	private CargaDeDatos cargaDeDatos;
	private Grafo grafo;



	/**
	 * Create the application.
	 */
	public Vista() {
		grafo = new Grafo(); 
		mapa = new Mapa( grafo);
		
		cargaDeDatos = new CargaDeDatos(mapa, grafo);
		mapa.setGrafo(grafo);
		mapa.setPanelCarga(cargaDeDatos);
		grafo.agregarObserver(mapa);
		grafo.agregarObserver(cargaDeDatos);
		initialize();
	}

	//////////////////
	public Vista(Grafo grafo) {
		this.grafo = grafo;
		this.mapa = new Mapa(grafo);

		this.cargaDeDatos = new CargaDeDatos(mapa, grafo);
		grafo.agregarObserver(mapa);
		grafo.agregarObserver(cargaDeDatos); 

		mapa.setGrafo(grafo);
		mapa.setPanelCarga(cargaDeDatos);

		initialize();
	}
	
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Parque Nacional");
		frame.setBounds(100, 100, 800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, mapa, cargaDeDatos);
		splitPane.setDividerLocation(500);
		frame.getContentPane().add(splitPane, BorderLayout.CENTER);
		
	
	}

	public Component getFrame() {
		return this.frame.getContentPane().getComponent(0);
	}
	
	public void refrescarMarcadores() {

	    mapa.removerMarcas();
	    mapa.actualizar(grafo);	   
	    cargaDeDatos.actualizar(grafo);
	}
}


