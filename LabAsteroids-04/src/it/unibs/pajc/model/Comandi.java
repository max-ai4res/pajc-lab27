package it.unibs.pajc.model;

import java.io.Serializable;

public record Comandi(double giro, boolean spinta, boolean fuoco) implements Serializable {
	public static final Comandi FERMO = new Comandi(0, false, false);
	
	public Comandi {
		giro = Math.max(Math.min(giro, 1), -1);
	}
}
