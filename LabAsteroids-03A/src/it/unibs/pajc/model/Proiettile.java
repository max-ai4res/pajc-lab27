package it.unibs.pajc.model;

import java.util.*;

public class Proiettile extends Entita {
	public static final double VELOCITA = 22;
	public static final double VITA = 1.1;
	
	private static final List<Vec2> PUNTI = List.of(new Vec2(-0.25, 0), new Vec2(0.25,0));
	private final Sagoma.Tipo tipo;
	private final double vita; // secondi di vita
	private final int giocatore; // chi l'ha sparato
	
	public Proiettile(int id, int giocatore, Vec2 posizione, Vec2 velocita, double angolo) {
		this(id, giocatore, posizione, velocita, angolo, Sagoma.Tipo.PROIETTILE, VITA);
	}
	
	public Proiettile(int id, int giocatore, Vec2 posizione, Vec2 velocita, double angolo, Sagoma.Tipo tipo,
			double vita) { 
		super(id, posizione);
		this.giocatore = giocatore;
		this.velocita = velocita;
		this.angolo = angolo;
		this.tipo = tipo;
		this.vita = vita;
	}
	
	@Override public double raggio()		{ return 0.25; }
	@Override public List<Vec2> punti() 	{ return PUNTI; }
	@Override public Sagoma.Tipo tipo() 	{ return tipo; }
	@Override public int giocatore()		{ return giocatore; }
	
	
	@Override
	public void postStepNext(double dt) {
		if(eta >= vita)
			spegni();
	}
	
}
