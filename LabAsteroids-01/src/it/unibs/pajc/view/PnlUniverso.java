package it.unibs.pajc.view;

import java.awt.*;
import java.awt.geom.*;
import java.util.List;

import javax.swing.JPanel;

import it.unibs.pajc.model.*;

public class PnlUniverso extends JPanel {
	protected Fotogramma fotogramma;
	
	public PnlUniverso() {
	}
	
	private double scala() {
		return Math.min(getWidth() / fotogramma.larghezza(), getHeight() / fotogramma.altezza());
	}
	
	private Rectangle2D campo() {
		double w = fotogramma.larghezza() * scala(), h = fotogramma.altezza() * scala();
		return new Rectangle2D.Double((getWidth() - w) / 2, (getHeight() - h) / 2, w, h);
	}
	
	public Point2D worldToScreen(Vec2 p) {
		Rectangle2D campo = campo();
		return new Point2D.Double(
				campo.getMinX() + p.x() * scala(),
				campo.getMaxY() - p.y() * scala());
	}
	
	public Vec2 screenToWorld(Point2D p) {
		Rectangle2D campo = campo();
		return new Vec2( 
				(p.getX() - campo.getMinX()) / scala(), 
				(campo.getMaxY() - p.getY()) / scala());
	}
	
	public AffineTransform worldToScreen(Vec2 posizione, double angolo) {
		Point2D centro = worldToScreen(posizione);
		AffineTransform t = new AffineTransform();
		t.translate(centro.getX(), centro.getY());
		t.scale(scala(), -scala());
		t.rotate(angolo);
		return t;
	}
	
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if(fotogramma == null)
			return;
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		Rectangle2D campo = campo();
		g2.setColor(Color.black);
		g2.fill(campo);
		
		g2.setColor(Color.white);
		for(Sagoma s: fotogramma.sagome()) {
			disegna(g2, s);
		}
	}
	
	private void disegna(Graphics2D g2, Sagoma s) {
		AffineTransform t = worldToScreen(s.posizione(), s.angolo());
		g2.draw(t.createTransformedShape(contorno(s.punti())));
	}

	private Shape contorno(List<Vec2> punti) {
		Path2D p = new Path2D.Double();
		p.moveTo(punti.get(0).x(), punti.get(0).y());
		for (Vec2 v : punti.subList(1, punti.size()))
            p.lineTo(v.x(), v.y());
        p.closePath();
        return p;
	}

	public void mostra(Fotogramma fotogramma) {
		this.fotogramma = fotogramma;
		repaint();
	}

}
