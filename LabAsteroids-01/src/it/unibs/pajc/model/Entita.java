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
	
	protected Entita(int id, Vec2 posizione) {
		this.id = id;
		this.posizione = posizione;
	}
	
	public int id() {return id; }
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
		return new Sagoma(id, tipo(), posizione, angolo, raggio(), punti(), segni());
	}
	
	
}
