package it.unibs.pajc.model;

import java.util.*;

public class Universo {
	private final double larghezza, altezza;
	private final Spaceship navicella;
	private int prossimoId = 1;
	
	public Universo(double larghezza, double altezza) {
		this.larghezza = larghezza;
		this.altezza = altezza;
		this.navicella = new Spaceship(prossimoId++, new Vec2(larghezza / 2, altezza / 2));
	}
	
	public double larghezza() { return larghezza; }
	public double altezza() { return altezza; }
	public Spaceship navicella() { return navicella; }
	
	public Fotogramma fotogramma() {
		List<Sagoma> sagome = new ArrayList<>();
		sagome.add(navicella.sagoma());
		return new Fotogramma(0, larghezza, altezza, sagome);
	}

	public void applicaComandi(Comandi comandi) {
		navicella.applicaComandi(comandi);
		
	}

	public void stepNext(double dt) {
		navicella.stepNext(dt, larghezza, altezza);
		
	}
}
