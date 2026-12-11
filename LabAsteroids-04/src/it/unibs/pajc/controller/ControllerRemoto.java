package it.unibs.pajc.controller;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import javax.swing.SwingUtilities;
import javax.swing.Timer;

import it.unibs.pajc.model.Comandi;
import it.unibs.pajc.model.Fotogramma;
import it.unibs.pajc.model.Universo;
import it.unibs.pajc.view.PnlUniverso;

public class ControllerRemoto implements Controller {
	
	private final PnlUniverso view;
	private final Tastiera tastiera;
	private final Socket server;
	private final ObjectOutputStream out;
	private final ObjectInputStream in;
	private Comandi comandiInviati = Comandi.FERMO;
	
	public ControllerRemoto(String host, int porta, PnlUniverso view) throws IOException {
		this.view = view;
		this.tastiera = new Tastiera(view);
		this.server = new Socket(host, porta);
		
		this.out = new ObjectOutputStream(server.getOutputStream());
		this.out.flush();
		this.in = new ObjectInputStream(server.getInputStream());
		int giocatore = this.in.readInt();
		view.setGiocatore(giocatore);
		avvia();
	}
	
	
	private final Timer timer = new Timer(16, e-> mandaComandi());
	@Override
	public void avvia() {
		timer.start();
		Thread lettore = new Thread(this::riceviFotogramma);
		lettore.setDaemon(true);
		lettore.start();		
	}
	
	@Override
	public void ferma() {
		timer.stop();
		try { server.close(); } catch(IOException ex) { }
		
	}
	
	private void mandaComandi() {
		Comandi cmd = tastiera.comandi();
		if(cmd.equals(comandiInviati))
			return;
		
		try {
			out.writeObject(cmd);
			out.reset();
			out.flush();
			comandiInviati = cmd;
		} catch(IOException ex) {
			ferma();
		}
	}
	
	private void riceviFotogramma() {
		try {
			while(true) {
				Fotogramma f = (Fotogramma) in.readObject();
				SwingUtilities.invokeLater(()->view.mostra(f));
			}
		} catch(Exception ex) {
			SwingUtilities.invokeLater(this::ferma);
		}
	}
	

}
