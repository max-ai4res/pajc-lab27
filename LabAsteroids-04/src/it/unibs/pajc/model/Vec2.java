package it.unibs.pajc.model;

import java.io.Serializable;

public record Vec2(double x, double y) implements Serializable {
	
	public static final Vec2 ZERO = new Vec2(0,0);
	
	public Vec2 piu(Vec2 v) { return new Vec2(x+v.x, y+v.y); }
	public Vec2 meno(Vec2 v) { return new Vec2(x-v.x, y-v.y); }
	public Vec2 per(double k) { return new Vec2(x*k, y*k); }
	public double scalare(Vec2 v) { return x*v.x + y*v.y; }

	public double modulo() { return Math.hypot(x, y); }
	
	public Vec2 ruotato(double a) {
		double c = Math.cos(a), s = Math.sin(a);
		return new Vec2(x*c - y*s, x*s + y*c);
	}
	
	public static Vec2 polare(double modulo, double angolo) {
		return new Vec2(modulo * Math.cos(angolo), modulo * Math.sin(angolo));
	}
	
}
