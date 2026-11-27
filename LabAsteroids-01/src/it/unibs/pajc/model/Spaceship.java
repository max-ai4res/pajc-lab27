package it.unibs.pajc.model;

import java.util.List;

import it.unibs.pajc.model.Sagoma.Tipo;

public class Spaceship extends Entita {
	
	private static final List<Vec2> PUNTI = List.of(
			new Vec2(0.9, 0), new Vec2(-0.7, 0.6), 
			new Vec2(-0.35, 0), new Vec2(-0.7, -0.6));
	
	public Spaceship(int id, Vec2 posizione) {
		super(id, posizione);
		angolo = Math.PI / 2;
	}
	
	public List<Vec2> punti() {
		return PUNTI;
	}

	public Tipo tipo() { return Sagoma.Tipo.NAVICELLA;	}
	public double raggio() { return 0.9; }

	
	private Comandi comandi;
	public void applicaComandi(Comandi comandi) {
		this.comandi = comandi;
	}
	
	public final void stepNext(double dt, double larghezza, double altezza) {
		velocitaAngolare = comandi.giro() * Math.toRadians(240) * dt * 5 ;
		if(comandi.spinta())
			velocita = velocita.piu(Vec2.polare(12 *dt, angolo));
		
		velocita = velocita.per(Math.exp(-0.35 * dt));
		
		angolo += velocitaAngolare * dt;
		posizione = posizione.piu(velocita.per(dt));
		eta += dt;
	}

	
}
