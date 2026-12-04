package it.unibs.pajc.model;

import java.util.List;

public record Fotogramma(double tempo, double larghezza, double altezza, 
		List<Sagoma> sagome) {

	public Fotogramma {
		sagome = List.copyOf(sagome);
	}
}
