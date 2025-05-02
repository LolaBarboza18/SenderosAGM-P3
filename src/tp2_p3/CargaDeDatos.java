package tp2_p3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CargaDeDatos extends JPanel {

	private Mapa mapa;
	private Grafo grafo;

	private JComboBox<String> comboEst1;
	private JComboBox<String> comboEst2;
	private JTextField campoImpacto;
	private JButton botonConectar;

	public CargaDeDatos(Mapa mapa, Grafo grafo) {
		this.mapa = mapa;
		this.grafo = grafo;

		setLayout(new GridLayout(4, 2, 10, 10));

		comboEst1 = new JComboBox<>();
		comboEst2 = new JComboBox<>();
		campoImpacto = new JTextField();
		botonConectar = new JButton("Conectar estaciones");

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

		actualizarCombos();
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
	    
	    if (est1 == null || est2 == null || est1.equals(est2)) {
	        JOptionPane.showMessageDialog(this, "Debe elegir dos estaciones distintas.");
	        return;
	    }

	    Integer impacto = validarImpacto();
	    if (impacto == null) return;

	    try {
	        grafo.conectarEstaciones(est1, est2, impacto);
	        mapa.dibujarSendero(est1, est2);
	        JOptionPane.showMessageDialog(this, "Sendero agregado correctamente.");
	    } catch (IllegalArgumentException ex) {
	        JOptionPane.showMessageDialog(this, ex.getMessage());
	    }
	}

	private Integer validarImpacto() {
	    try {
	        int impacto = Integer.parseInt(campoImpacto.getText());
	        if (impacto < 1 || impacto > 10) throw new NumberFormatException();
	        return impacto;
	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(this, "El impacto debe ser un número entre 1 y 10.");
	        return null;
	    }
	}
	
	public void refrescar() {
		actualizarCombos();
	}
}