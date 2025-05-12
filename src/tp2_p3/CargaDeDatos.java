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

	public CargaDeDatos(Mapa m, Grafo g) {
		this.mapa = m;
		this.grafo = g;

		setLayout(new GridLayout(5, 2, 10, 10));

		comboEst1 = new JComboBox<>();
		comboEst2 = new JComboBox<>();
		campoImpacto = new JTextField();
		botonConectar = new JButton("Conectar estaciones");
		//
		botonGuardarGrafo = new JButton("Guardar grafo");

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
		add(new JLabel(""));
			add(botonGuardarGrafo);
			
			botonGuardarGrafo.addActionListener(new ActionListener() {
				@Override
			    public void actionPerformed(ActionEvent e) {
			        guardarGrafo(grafo);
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
	
	@Override
	public void actualizar(Grafo grafo) {
		actualizarCombos();
		
		actualizarSenderos(grafo);
		
		
	}
	
	private void guardarGrafo(Grafo grafo) {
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