package tp2_p3;

import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;
import org.openstreetmap.gui.jmapviewer.MapPolygonImpl;
import org.openstreetmap.gui.jmapviewer.interfaces.ICoordinate;

import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Color;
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
	 private ArrayList<MapPolygonImpl> senderosDibujados;

	public Mapa(Grafo g) {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		mapa = new JMapViewer();
		estaciones = new HashMap<>();
		grafo = g;
		senderosDibujados = new ArrayList<>(); 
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
			MapPolygonImpl sendero = new MapPolygonImpl(c1, c2, c1);
			
			try {
				int impacto = grafo.getImpacto(est1, est2);
				Color color;
				
				if (impacto >= 1 && impacto <= 4) {
					color = Color.GREEN; 
				} else if (impacto >= 5 && impacto <= 7) {
					color = Color.ORANGE; 
				} else {
					color = Color.RED; 
				}
				
				sendero.setColor(color);
			} catch (IllegalArgumentException ex) {
				sendero.setColor(Color.BLACK);
			}
			
			mapa.addMapPolygon(sendero);
			senderosDibujados.add(sendero); 
			mapa.repaint();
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
	

	public void limpiarSenderos() {
        for (MapPolygonImpl sendero : senderosDibujados) {
            mapa.removeMapPolygon(sendero);
        }
        senderosDibujados.clear();
        mapa.repaint();
    }
	
	public void removerMarcas() {
	    mapa.removeAllMapMarkers();
	    limpiarSenderos();
	}
	
}