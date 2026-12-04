package it.unibs.pajc.controller;

import javax.swing.Timer;

import it.unibs.pajc.model.*;
import it.unibs.pajc.view.*;

public class ControllerLocale implements Controller {

	private final Universo universo;
	private final PnlUniverso view;
	private final Tastiera tastiera;
	private final Timer timer = new Timer(16, e -> stepNext());
	private long ultimo;
	
	public ControllerLocale(Universo u, PnlUniverso v) {
		this.universo = u;
		this.view = v;
		this.tastiera = new Tastiera(v);
		avvia();
	}

	@Override
	public void avvia() {
		ultimo = System.nanoTime();
		timer.start();
	}

	@Override
	public void ferma() {
		timer.stop();
	}

	private void stepNext() {
		long adesso = System.nanoTime();
		double dt = (adesso - ultimo) / 1e9;
		ultimo = adesso;
		universo.applicaComandi(tastiera.comandi());
		universo.stepNext(dt);
		view.mostra(universo.fotogramma());
	}
	
}
