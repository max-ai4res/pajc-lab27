package it.unibs.pajc.model;

import java.util.List;
import java.util.Set;

public abstract class Entita {
	private final int id;
	protected Vec2 posizione;
	protected Vec2 velocita = Vec2.ZERO;
	protected double angolo;
	protected double velocitaAngolare;
	protected double eta;
	public boolean viva = true;
	
	public boolean viva() { return viva; }
	void spegni() { viva = false; }
	
	protected Entita(int id, Vec2 posizione) {
		this.id = id;
		this.posizione = posizione;
	}
	
	public int id() {return id; }
	/** Di chi è: il numero del giocatore, 0 se non è di nessuno. */
	public int giocatore() { return 0; }
	public Vec2 posizione() { return posizione; }
	public Vec2 velocita() { return velocita; }
	public double angolo() { return angolo; }
	public double velocitaAngolare() { return velocitaAngolare; }
	public double eta() { return eta; }
	
	public abstract Sagoma.Tipo tipo();
	public abstract double raggio();
	public abstract List<Vec2> punti();
	public Set<Sagoma.Segno> segni() { return Set.of(); }
	
	public Sagoma sagoma() {
		return new Sagoma(id, tipo(), giocatore(), posizione, angolo, raggio(), punti(), segni());
	}
	
	public void preStepNext(double dt) { }
	public void postStepNext(double dt) { }
	
	public final void stepNext(double dt, double larghezza, double altezza) {
		preStepNext(dt);
		angolo += velocitaAngolare * dt;
		posizione = posizione.piu(velocita.per(dt));
		posizione = new Vec2(toro(posizione.x(), larghezza), toro(posizione.y(), altezza));
		eta += dt;
		postStepNext(dt);
	}
	
	static double toro(double v, double dimensione) {
		return ((v % dimensione) + dimensione) % dimensione;
	}
	
	public List<Vec2> contorno(Vec2 centro) {
		return punti().stream().map(p -> p.ruotato(angolo).piu(centro)).toList();
	}
	
}




