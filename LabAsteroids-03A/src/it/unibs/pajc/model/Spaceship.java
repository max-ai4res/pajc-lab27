package it.unibs.pajc.model;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import it.unibs.pajc.model.Sagoma.Tipo;

public class Spaceship extends Entita {
	
	private static final List<Vec2> PUNTI = List.of(
			new Vec2(0.9, 0), new Vec2(-0.7, 0.6), 
			new Vec2(-0.35, 0), new Vec2(-0.7, -0.6));
	
	private final int giocatore;
	
	public Spaceship(int id, int giocatore, Vec2 posizione) {
		super(id, posizione);
		this.giocatore = giocatore;
		angolo = Math.PI / 2;
	}
	
	public List<Vec2> punti() {
		return PUNTI;
	}

	public Tipo tipo() { return Sagoma.Tipo.NAVICELLA;	}
	@Override public int giocatore() { return giocatore; }
	public double raggio() { return 0.9; }

	
	private Comandi comandi = Comandi.FERMO;
	public void applicaComandi(Comandi comandi) {
		this.comandi = comandi;
	}
	
	
	public static final double GIRO_MASSIMO = Math.toRadians(240); 	// rad/s
	public static final double RAMPA_GIRO = Math.toRadians(1800); 	// rad/s2
	public static final double SPINTA = 12; 						// m/s2
	public static final double ATTRITO = 0.35;
	public static final double VELOCITA_MASSIMA = 14;
	@Override
	public void preStepNext(double dt) {
		if(!presente())
			return;
		
		double voluto = comandi.giro() * GIRO_MASSIMO;
		double cambio = RAMPA_GIRO * dt;
		velocitaAngolare += Math.max(-cambio, Math.min(cambio, voluto-velocitaAngolare));
		
		if(comandi.spinta())
			velocita = velocita.piu(Vec2.polare(SPINTA * dt, angolo));
		
		velocita = velocita.per(Math.exp(-ATTRITO * dt));
		
		double v = velocita.modulo();
		
		if(v > VELOCITA_MASSIMA)
			velocita = velocita.per(VELOCITA_MASSIMA / v);
	}

	@Override
	public void postStepNext(double dt) {
		if(ricarica > 0)
			ricarica -= dt;
		if(attesa > 0) {
			attesa -= dt;
			if(attesa <=0)
				invulnerabile = INVULNERABILITA;
		} else if(invulnerabile > 0) {
			invulnerabile -= dt;
		}
	}
	
	// GESTIONE PROIETTILE
	public static final double ATTESA_RINASCITA = 1.5;
	public static final double INVULNERABILITA = 3.0;
	public static final double FREQ_SPARO = 0.18;
	
	private double attesa;
	private double invulnerabile;
	private double ricarica;
	
	public boolean presente() { return attesa <= 0; }
	public boolean invulnerabile() { return invulnerabile > 0; }
	public boolean vulnerabile() { return !invulnerabile() && presente(); }
	
	boolean prontaAlFuoco() { return presente() && comandi.fuoco() && ricarica <= 0; }
	void haSparato() { ricarica = FREQ_SPARO; }
	/** Per un po' niente può colpirla: per chi entra a gioco cominciato. */
	void proteggi() { invulnerabile = INVULNERABILITA; }
	Vec2 punta() { return posizione.piu(Vec2.polare(raggio(), angolo)); }
	
	void distruggi(Vec2 rinascita, boolean rinasce) {
		posizione = rinascita;
		velocita = Vec2.ZERO;
		velocitaAngolare = 0.;
		angolo = Math.PI / 2;
		attesa = rinasce ? ATTESA_RINASCITA : Double.POSITIVE_INFINITY;
	}
	
	public Set<Sagoma.Segno> segni() {
		Set<Sagoma.Segno> segni = EnumSet.noneOf(Sagoma.Segno.class);
		if(comandi.spinta()) segni.add(Sagoma.Segno.MOTORE);
		if(invulnerabile()) segni.add(Sagoma.Segno.INVULNERABILE);
		return segni;
	}
	
	
}
