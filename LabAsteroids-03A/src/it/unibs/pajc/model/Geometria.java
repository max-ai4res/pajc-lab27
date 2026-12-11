package it.unibs.pajc.model;

import java.util.List;

/**
 * La geometria delle collisioni, scritta a mano: il Model non usa java.awt.
 */
public final class Geometria {

	private Geometria() { }

	/** La differenza d riportata alla più corta in un universo toroidale. */
	public static double piuCorta(double d, double m) {
		return d - m * Math.round(d / m);
	}

	/** Da che parte sta c rispetto alla retta da a verso b: positivo a sinistra, negativo a destra. */
	private static double lato(Vec2 a, Vec2 b, Vec2 c) {
		return (b.x() - a.x()) * (c.y() - a.y()) - (b.y() - a.y()) * (c.x() - a.x());
	}

	/** I segmenti ab e cd si incrociano: gli estremi di ciascuno stanno da parti opposte dell'altro. */
	public static boolean siIncrociano(Vec2 a, Vec2 b, Vec2 c, Vec2 d) {
		return lato(a, b, c) * lato(a, b, d) < 0 && lato(c, d, a) * lato(c, d, b) < 0;
	}

	/**
	 * Il punto è dentro il poligono: una semiretta verso destra ne attraversa il contorno un
	 * numero dispari di volte. Vale anche per i poligoni non convessi.
	 */
	public static boolean contiene(List<Vec2> poligono, Vec2 p) {
		boolean dentro = false;
		for (int i = 0, j = poligono.size() - 1; i < poligono.size(); j = i++) {
			Vec2 a = poligono.get(i), b = poligono.get(j);
			if ((a.y() > p.y()) != (b.y() > p.y())
					&& p.x() < a.x() + (b.x() - a.x()) * (p.y() - a.y()) / (b.y() - a.y()))
				dentro = !dentro;
		}
		return dentro;
	}

	/** Il segmento pq tocca il poligono: ne incrocia un lato oppure ci sta dentro. */
	public static boolean tocca(List<Vec2> poligono, Vec2 p, Vec2 q) {
		for (int i = 0, j = poligono.size() - 1; i < poligono.size(); j = i++)
			if (siIncrociano(poligono.get(j), poligono.get(i), p, q))
				return true;
		return contiene(poligono, p);
	}

	/** Due poligoni si toccano: due lati si incrociano, oppure uno sta tutto dentro l'altro. */
	public static boolean siToccano(List<Vec2> a, List<Vec2> b) {
		for (int i = 0, j = a.size() - 1; i < a.size(); j = i++)
			if (tocca(b, a.get(j), a.get(i)))
				return true;
		return contiene(a, b.get(0));
	}
}
