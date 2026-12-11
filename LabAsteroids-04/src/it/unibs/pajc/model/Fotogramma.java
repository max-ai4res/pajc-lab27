package it.unibs.pajc.model;

import java.io.Serializable;
import java.util.List;

public record Fotogramma(double tempo, double larghezza, double altezza, 
		List<Sagoma> sagome) implements Serializable {

	public Fotogramma {
		sagome = List.copyOf(sagome);
	}
}
