package it.unibs.pajc.model;

public record Comandi(double giro, boolean spinta, boolean fuoco) {
	public static final Comandi FERMO = new Comandi(0, false, false);
	
	public Comandi {
		giro = Math.max(Math.min(giro, 1), -1);
	}
}
