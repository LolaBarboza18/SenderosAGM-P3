package tp2_p3;

import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;
import org.openstreetmap.gui.jmapviewer.MapPolygonImpl;
import org.openstreetmap.gui.jmapviewer.interfaces.ICoordinate;

import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Point;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Mapa extends JPanel implements Observer{

	private JMapViewer mapa;
	private Map<String, Coordinate> estaciones;
	private Grafo grafo;
	private CargaDeDatos panelCarga;

	public Mapa(Grafo g) {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		mapa = new JMapViewer();
		estaciones = new HashMap<>();
		grafo = g;
		mapa.setZoom(5); // zoom inicial
		mapa.setDisplayPosition(new Coordinate(-40.0, -65.0), 5); // argentina!!!
		add(mapa, BorderLayout.CENTER);

		mapa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (SwingUtilities.isLeftMouseButton(e)) {
					ICoordinate icoord = mapa.getPosition(e.getPoint());
					Coordinate coord = new Coordinate(icoord.getLat(), icoord.getLon());
					agregarEstacion(coord);
				}
			}
		});
	}

	private void agregarEstacion(Coordinate coord) {
		String nombre = JOptionPane.showInputDialog(this, "Nombre de la estación:");
		try {
			grafo.agregarEstacion(nombre,coord);
		}  catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}


	public Map<String, Coordinate> getEstaciones() {
		return estaciones;
	}

	public ICoordinate darPosicion(Point point) {
		return mapa.getPosition(point.x, point.y);
	}

	public void dibujarSendero(String est1, String est2) {
		Coordinate c1 = estaciones.get(est1);
		Coordinate c2 = estaciones.get(est2);
		if (c1 != null && c2 != null) {
			mapa.addMapPolygon(new MapPolygonImpl(c1, c2, c1));
			mapa.repaint();
			System.out.println("fsdgsdg");
		}
	}

	public void setGrafo(Grafo grafo) {
		this.grafo = grafo;
	}

	public void setPanelCarga(CargaDeDatos panelCarga) {
		this.panelCarga = panelCarga;
	}

	@Override
	public void actualizar(Grafo grafo) {
		actualizarEstaciones(grafo);
	}

	private void actualizarEstaciones(Grafo grafo) {
		ArrayList <Coordinate> ListadoCoordenadas = grafo.listadoCoordenadas();
		ArrayList <String> ListadoEstaciones = grafo.listadoEstaciones();
		for (int i = 0; i < ListadoEstaciones.size(); i++) {
			estaciones.put(ListadoEstaciones.get(i), ListadoCoordenadas.get(i));
			mapa.addMapMarker(new MapMarkerDot(ListadoEstaciones.get(i), ListadoCoordenadas.get(i)));
		}
		
	}
	
	///////////////////////////
//	public void refrescarMarcadores() {
//		// Primero borrás todo
//		mapa.removeAllMapMarkers();
//		//actualizar estaciones
//		actualizarEstaciones(grafo);
//		// Y también cada sendero
//		for (int i = 0; i < grafo.listadoEstaciones().size(); i++) {
//			for (int j = i+1; j < grafo.listadoEstaciones().size(); j++) {
//				if (grafo.existeSendero(grafo.getNombreEstacion(i), grafo.getNombreEstacion(j))) {
//					String e1 = grafo.getNombreEstacion(i);
//					String e2 = grafo.getNombreEstacion(j);
//					dibujarSendero(e1, e2);
//				}
//			}
//		}
//	}
	
	public void removerMarcas() {
	    mapa.removeAllMapMarkers();
	}
	
}
