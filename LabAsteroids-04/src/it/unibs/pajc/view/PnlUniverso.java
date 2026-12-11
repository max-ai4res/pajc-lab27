package it.unibs.pajc.view;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

import it.unibs.pajc.model.*;

public class PnlUniverso extends JPanel {
	protected Fotogramma fotogramma;
	private int giocatore;		// chi guarda: le sue cose hanno il colore di sempre
	
	public void setGiocatore(int giocatore) { this.giocatore = giocatore; }
	
	public PnlUniverso() {
		setBackground(FONDO);
		setPreferredSize(new Dimension(1000, 640));
		addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				requestFocusInWindow();
			}
		});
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
	
	
	private static final Color FONDO = Color.BLACK;
	private static final Color LINEA = new Color(0xF2F2F2);
	private static final Color LINEA_ALTRI = new Color(0x6FC3FF);	// navicelle e colpi degli altri
	private static final Color CORNICE = new Color(0x2A2F36);
	private static final Color LINEA_ATTENUATA = new Color(0x55595E);
	private static final Color FIAMMA = new Color(0xFFB347);
	
	private static final BasicStroke TRATTO = 
			new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if(fotogramma == null)
			return;
		
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
		
		Rectangle2D campo = campo();
		g2.setColor(CORNICE);
		g2.draw(campo);
		g2.clip(campo);
		
		g2.setStroke(TRATTO);
		for(Sagoma s: fotogramma.sagome()) {
			for(Vec2 copia: copie(s))
				disegna(g2, s, copia);
		}
		
		g2.dispose();
	}
	
	private List<Vec2> copie(Sagoma s) {
		double l = fotogramma.larghezza(), h = fotogramma.altezza(), r = s.raggio();
		
		List<Vec2> copie = new ArrayList<>();
		
		for(int i=-1; i<=1; i++) {
			for(int j=-1; j<=1; j++) {
				Vec2 p = s.posizione().piu(new Vec2(i*l, j*h));
				if(p.x() > -r && p.x() < l + r && p.y() > -r && p.y() < h + r)
					copie.add(p);
			}
		}
		
		return copie;
		
	}
	
	private void disegna(Graphics2D g2, Sagoma s, Vec2 posizione) {
		AffineTransform t = worldToScreen(posizione, s.angolo());
		// la navicella appena rinata lampeggia: per ora niente può colpirla
		boolean attenuata = s.ha(Sagoma.Segno.INVULNERABILE) && (int) (fotogramma.tempo() * 8) % 2 == 0;
		boolean altrui = s.giocatore() != 0 && s.giocatore() != giocatore;
		g2.setColor(attenuata ? LINEA_ATTENUATA : altrui ? LINEA_ALTRI : LINEA);
		g2.draw(t.createTransformedShape(contorno(s.punti())));

		if(s.ha(Sagoma.Segno.MOTORE)) {
			g2.setColor(FIAMMA);
			g2.draw(t.createTransformedShape(fiamma()));
		}
	}
	
	private Shape fiamma() {
		double l = 0.75 + 0.35 * Math.sin(fotogramma.tempo() * 55);
		Path2D p = new Path2D.Double();
		p.moveTo(-0.52, 0.3);
		p.lineTo(-0.52 - l, 0.0);
		p.lineTo(-0.52, -0.3);
		return p;
		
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
