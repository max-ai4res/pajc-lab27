package it.unibs.pajc.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import it.unibs.pajc.model.Sagoma.Tipo;

public class Asteroide extends Entita {
	public enum Taglia {
		GRANDE(2.6, 20), MEDIO(1.5, 50), PICCOLO(0.8, 100);
		
		public final double raggio;
		public final int punti;
		Taglia(double raggio, int punti) {
			this.raggio = raggio;
			this.punti = punti;
		}
		
		public Taglia piuPiccola() {
			return this == GRANDE ? MEDIO : this == MEDIO ? PICCOLO : null;
		}
	}
	
	private final Taglia taglia;
	private final List<Vec2> punti;
	
	public Asteroide(int id, Vec2 posizione, Vec2 velocita, Taglia taglia, Random rnd) {
		super(id, posizione);
		this.velocita = velocita;
		this.taglia = taglia;
		this.velocitaAngolare = (rnd.nextDouble() - 0.5) * 1.2;
		this.angolo = rnd.nextDouble() * Math.PI * 2;
		this.punti = contorno(taglia.raggio, rnd);
	}
	
	private static List<Vec2> contorno(double raggio, Random rnd) {
		int nvertici = 9 + rnd.nextInt(4);
		List<Vec2> punti = new ArrayList<Vec2>();
		for(int i=0; i<nvertici; i++) {
			double angolo = (i + (rnd.nextDouble() - 0.5) * 0.6) * 2 * Math.PI / nvertici;
			punti.add(Vec2.polare(raggio * (0.55+0.45*rnd.nextDouble()), angolo));
		}
		
		return List.copyOf(punti);
	}
	
	public Taglia taglia() { return taglia; }
	@Override	public double raggio() { return taglia.raggio; }
	@Override	public List<Vec2> punti() { return punti; }
	@Override	public Tipo tipo() { return Sagoma.Tipo.ASTEROIDE; }

}









