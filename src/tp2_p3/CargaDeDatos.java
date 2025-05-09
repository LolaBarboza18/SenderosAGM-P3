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

	private JComboBox<String> comboEst1;
	private JComboBox<String> comboEst2;
	private JTextField campoImpacto;
	private JButton botonConectar;
	//
	private JButton botonGuardarGrafo;
	private JButton botonCargarGrafo;

	public CargaDeDatos(Mapa mapa, Grafo grafo) {
		this.mapa = mapa;
		this.grafo = grafo;

		setLayout(new GridLayout(5, 2, 10, 10));

		comboEst1 = new JComboBox<>();
		comboEst2 = new JComboBox<>();
		campoImpacto = new JTextField();
		botonConectar = new JButton("Conectar estaciones");
		//
		botonGuardarGrafo = new JButton("Guardar grafo");
		botonCargarGrafo = new JButton("Cargar grafo");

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

	/////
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
			
			add(botonCargarGrafo);
			
			botonCargarGrafo.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					JFileChooser fc = new JFileChooser();
				    fc.setDialogTitle("Abrir grafo desde...");
				    int opcion = fc.showOpenDialog(CargaDeDatos.this);
				    
				    if (opcion == JFileChooser.APPROVE_OPTION) {
				        File archivo = fc.getSelectedFile();
				        grafo.cargarDesdeArchivo(archivo.getAbsolutePath());
				        // Una vez cargado, refrescamos la lista de combos y el mapa
				        actualizarCombos();
				        mapa.refrescarMarcadores(); // tendrías que implementar un método en Mapa
				        JOptionPane.showMessageDialog(CargaDeDatos.this,
				            "Grafo cargado desde:\n" + archivo.getAbsolutePath(),
				            "Éxito", JOptionPane.INFORMATION_MESSAGE);
					
				    }
				}
			});	

	}

	private void actualizarCombos() {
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
	    int impacto = Integer.parseInt(campoImpacto.getText());
	    try {
	    	grafo.conectarEstaciones(est1, est2, impacto);
	    }  catch (IllegalArgumentException ex) {
	        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	    }
	}



	@Override
	public void actualizar(Grafo grafo) {
		actualizarCombos();
		
		actualizarSenderos(grafo);
		
		
	}

	private void actualizarSenderos(Grafo grafo) {
		ArrayList <String> ListadoEstaciones = grafo.listadoEstaciones();
		for (int i = 0; i < ListadoEstaciones.size(); i++) {
			for (int j = 0; j < ListadoEstaciones.size(); j++) {
				if (grafo.existeSendero(ListadoEstaciones.get(i), ListadoEstaciones.get(j))){
					mapa.dibujarSendero(ListadoEstaciones.get(i), ListadoEstaciones.get(j));
				}
			}
		
		}
	}
}