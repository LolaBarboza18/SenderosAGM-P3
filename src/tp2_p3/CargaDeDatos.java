package tp2_p3;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;

public class CargaDeDatos extends JPanel implements Observer{

	private Mapa mapa;
	private Grafo grafo;
	private AGM agm;

	private JComboBox<String> comboEst1;
	private JComboBox<String> comboEst2;
	private JTextField campoImpacto;
	private JButton botonConectar;
	private JComboBox<String> algoritmosMenu;
	private JButton botonGuardarGrafo;
	private JButton botonMostrarAGM;
	private JButton restaurarGrafoOriginal;

	public CargaDeDatos(Mapa mapa, Grafo grafo) {
		this.mapa = mapa;
		this.grafo = grafo;
		this.agm = new AGM();
		this.agm.agregarObserver(this);

		setLayout(new GridLayout(0, 2, 10, 10));

		comboEst1 = new JComboBox<>();
		comboEst2 = new JComboBox<>();
		campoImpacto = new JTextField();
		botonConectar = new JButton("Conectar estaciones");
		String[] algoritmos = {"Kruskal", "Prim"};
		algoritmosMenu = new JComboBox<>(algoritmos);

		add(new JLabel("Estación 1:"));
		add(comboEst1);
		add(new JLabel("Estación 2:"));
		add(comboEst2);
		add(new JLabel("Impacto ambiental:"));
		add(campoImpacto);
		add(new JLabel(""));
		add(botonConectar);

		botonConectar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				conectarEstaciones();
			}
		});
		
		add(new JLabel("Algoritmo: "));
		add(algoritmosMenu);
		restaurarGrafoOriginal = new JButton("Restarurar Grafo");
		add(restaurarGrafoOriginal);
		restaurarGrafoOriginal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				restaurarGrafo();
			}
		});
		botonMostrarAGM = new JButton("Mostrar camino mínimo");
		add(botonMostrarAGM);
		botonMostrarAGM.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 mostrarCaminoMinimo();
			}
		});
		
		add(new JLabel(""));
		botonGuardarGrafo = new JButton("Guardar grafo");
		add(botonGuardarGrafo);
		
		botonGuardarGrafo.addActionListener(new ActionListener() {
			@Override
		    public void actionPerformed(ActionEvent e) {
		        JFileChooser fc = new JFileChooser();
		        fc.setDialogTitle("Guardar grafo en...");
		        int opcion = fc.showSaveDialog(CargaDeDatos.this); 

		        if (opcion == JFileChooser.APPROVE_OPTION) {
		            File archivo = fc.getSelectedFile();
		            grafo.guardarEnArchivo(archivo.getAbsolutePath());
		            JOptionPane.showMessageDialog(CargaDeDatos.this,
		                "Grafo guardado en:\n" + archivo.getAbsolutePath(),
		                "Éxito", JOptionPane.INFORMATION_MESSAGE);
		        }
		    }
		});

	}

	public void actualizarCombos() {
		comboEst1.removeAllItems();
		comboEst2.removeAllItems();

		for (String nombre : mapa.getEstaciones().keySet()) {
			comboEst1.addItem(nombre);
			comboEst2.addItem(nombre);
		}
	}
	
	private void conectarEstaciones() {
		String est1 = (String) comboEst1.getSelectedItem();
		String est2 = (String) comboEst2.getSelectedItem();
		try {
			if (campoImpacto.getText() == null){
				throw new IllegalArgumentException("Debe ingresar un peso");
			} else {
				int impacto = Integer.parseInt(campoImpacto.getText());
				grafo.conectarEstaciones(est1, est2, impacto);
				campoImpacto.setText("");
			}
		}  catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}


	private void mostrarCaminoMinimo() {
		try {
			if (grafo.tamano() < 2) {
				JOptionPane.showMessageDialog(this, 
						"Se necesitan al menos 2 estaciones para calcular el camino mínimo.", 
						"Advertencia", JOptionPane.WARNING_MESSAGE);
				return;
			}
			String opcionSeleccionada = (String) algoritmosMenu.getSelectedItem();
			if(opcionSeleccionada == "Kruskal") {
				agm.construirAGMKruskal(grafo);
			} else {
				agm.construirAGMPrim(grafo);
			}
			

		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(this, 
					"Error al generar el camino mínimo: " + ex.getMessage(), 
					"Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	@Override
	public void actualizar(Grafo grafo) {
		actualizarCombos();
		actualizarSenderos(grafo);
		mostrarCaminoMinimo(agm);
	}

	private void actualizarSenderos(Grafo grafo) {
		ArrayList <String> ListadoEstaciones = grafo.listadoEstaciones();
		for (int i = 0; i < ListadoEstaciones.size(); i++) {
			for (int j = i + 1; j < ListadoEstaciones.size(); j++) { 
				if (grafo.existeSendero(ListadoEstaciones.get(i), ListadoEstaciones.get(j))){
					mapa.dibujarSendero(ListadoEstaciones.get(i), ListadoEstaciones.get(j));
				}
			}
		}
	}
	
	private void mostrarCaminoMinimo(AGM agm) {
		if ( agm != null && agm.devolverAGM().tamano() != 0) {	
			int impactoTotal = agm.impactoTotal();
			ArrayList<Arista> conexionesAGM = agm.conexiones();
			mapa.limpiarSenderos();

			for (Arista arista : conexionesAGM) {
				ArrayList<String> estaciones = new ArrayList<>(arista.darEstaciones());
				if (estaciones.size() >= 2) {
					mapa.dibujarSendero(estaciones.get(0), estaciones.get(1));
				}
			}

			JOptionPane.showMessageDialog(this, 
					"Camino mínimo generado con éxito.\nImpacto ambiental total: " + impactoTotal, 
					"Información", JOptionPane.INFORMATION_MESSAGE);
		}
	}
	    
	 private void restaurarGrafo() {
		 mapa.limpiarSenderos();
		 actualizarSenderos(grafo);
	 }
}