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
		if(navicella.presente())
			sagome.add(navicella.sagoma());
		
		for(Proiettile p: proiettili)
			sagome.add(p.sagoma());
		
		return new Fotogramma(tempo, larghezza, altezza, sagome);
	}

	public void applicaComandi(Comandi comandi) {
		navicella.applicaComandi(comandi);
		
	}

	public static final double PASSO = 1.0 /  120;
	public static final double DT_MAX = 0.1;
	private double tempo;
	private double accumulatore;
	
	public double tempo() { return tempo; }
	
	public void stepNext(double dt) {
		accumulatore += Math.min(dt, DT_MAX);
		while(accumulatore > PASSO - 1e-12) {
			stepNext();
			accumulatore -= PASSO;
		}
		
	}
	
	private void stepNext() {
		navicella.stepNext(PASSO, larghezza, altezza);
		
		for(Proiettile p: proiettili)
			p.stepNext(PASSO, larghezza, altezza);
		tempo += PASSO;
		
		spara();
		
		proiettili.removeIf(p -> !p.viva());
	}
	
	
	private void spara() {
		if(!navicella.prontaAlFuoco() || proiettili.size() >= PROIETTILI_MASSIMI)
			return;
		
		Vec2 v = navicella.velocita().piu(Vec2.polare(Proiettile.VELOCITA, navicella.angolo()));
		Proiettile p = new Proiettile(prossimoId++, navicella.punta(), v, navicella.angolo());
		proiettili.add(p);
		navicella.haSparato();
	}
	
	// PROIETTILI
	public static final int PROIETTILI_MASSIMI = 6;
	private final List<Proiettile> proiettili = new ArrayList<Proiettile>();
}

















