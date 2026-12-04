package it.unibs.pajc.model;

import java.util.List;
import java.util.Set;

public record Sagoma(int id, Tipo tipo, Vec2 posizione, double angolo, 
		double raggio, List<Vec2> punti, Set<Segno> segni) {
	
	public enum Tipo { NAVICELLA, ASTEROIDE, PROIETTILE, UFO, COLPO_UFO }
	public enum Segno { MOTORE, INVULNERABILE }
	
	public Sagoma {
		punti = List.copyOf(punti);
		segni = Set.copyOf(segni);
	}

	public boolean ha(Segno segno) { return segni.contains(segno); }
}
