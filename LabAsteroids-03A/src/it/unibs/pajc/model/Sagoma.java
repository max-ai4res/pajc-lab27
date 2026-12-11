package it.unibs.pajc.model;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

/**
 * Ciò che di un'entità serve per disegnarla.
 *
 * @param giocatore di chi è: il numero del giocatore per navicelle e proiettili, 0 per il resto
 */
public record Sagoma(int id, Tipo tipo, int giocatore, Vec2 posizione, double angolo, 
		double raggio, List<Vec2> punti, Set<Segno> segni) implements Serializable {
	
	public enum Tipo { NAVICELLA, ASTEROIDE, PROIETTILE, UFO, COLPO_UFO }
	public enum Segno { MOTORE, INVULNERABILE }
	
	public Sagoma {
		punti = List.copyOf(punti);
		segni = Set.copyOf(segni);
	}

	public boolean ha(Segno segno) { return segni.contains(segno); }
}
