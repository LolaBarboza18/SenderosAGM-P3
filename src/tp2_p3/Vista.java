package tp2_p3;


import javax.swing.*;

import java.awt.*;

public class Vista {

	private JFrame frame;
	private Mapa mapa;
	private CargaDeDatos cargaDeDatos;
	private Grafo grafo;

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					Vista window = new Vista();
//					window.frame.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the application.
	 */
	public Vista() {
		grafo = new Grafo(100); 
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
		grafo.agregarObserver(cargaDeDatos); // si CargaDeDatos también implementa Observer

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

		// este botón es temporal, después lo sacamos
		JButton botonMostrarGrafo = new JButton("Mostrar grafo en consola");
		botonMostrarGrafo.addActionListener(e -> {
			grafo.mostrarEstaciones();
			grafo.mostrarSenderos();
		});

		frame.getContentPane().add(botonMostrarGrafo, BorderLayout.SOUTH);

	}

	public Component getFrame() {
		return this.frame.getContentPane().getComponent(0);
	}
	
	public void refrescarMarcadores() {
		// Primero borrás todo
	    mapa.removerMarcas();
	    //actualizar estaciones
	    mapa.actualizarEstaciones(grafo);
	    // Y también cada sendero
	    for (int i = 0; i < grafo.listadoEstaciones().size(); i++) {
	        for (int j = i+1; j < grafo.listadoEstaciones().size(); j++) {
	            if (grafo.existeSendero(i, j)) {
	                String e1 = grafo.getNombreEstacion(i);
	                String e2 = grafo.getNombreEstacion(j);
	                mapa.dibujarSendero(e1, e2);
	            }
	        }
	    }
	    cargaDeDatos.actualizarCombos();
	}
}


