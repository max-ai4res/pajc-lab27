package it.unibs.pajc.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import it.unibs.pajc.model.Fotogramma;
import it.unibs.pajc.model.Universo;

public class AndroidServerApp {
	public static final int PORTA = 1234;
	public static final int MILLISEC_PER_SCATTO = 16;
	
	private final Universo universo = new Universo(40, 25);
	
	public static void main(String[] args) throws IOException {
		new AndroidServerApp().servi(PORTA);
	}
	
	public void servi(int porta) throws IOException {
		ScheduledExecutorService tempo = Executors.newSingleThreadScheduledExecutor();
		tempo.scheduleAtFixedRate(this::stepNext, 0, 
				MILLISEC_PER_SCATTO, TimeUnit.MILLISECONDS);
		
		
		try(ServerSocket server = new ServerSocket(porta);
		){
			System.out.println("Asteroids server avviato sulla porta: " + porta);
			
			while(true) {
				Socket client = server.accept();
				Thread.ofVirtual().start(() -> accogli(client));
			}
			
		} finally {
			tempo.shutdownNow();
		}
	}

	private void accogli(Socket client) {
		try (client) {
			Sessione s = new Sessione(client);
			System.out.println("Client connesso");
			entra(s);
			
			try {
				s.ascolta();
			} finally {
				esce(s);
			}
		} catch(IOException e) {
			System.out.println("errore di connessione");
		}
	}
	
	private long ultimo = System.nanoTime(); 
	private synchronized void stepNext() {
		try {
			long now = System.nanoTime();
			double dt = (now-ultimo) / 1e9;
			ultimo = now;
			
			for(Sessione s: sessioni) {
				universo.applicaComandi(s.giocatore(), s.comandi());
			}
			
			universo.stepNext(dt);
			
			Fotogramma f = universo.fotogramma();
			
			for(Sessione s: sessioni)
				s.invia(f);
			
		} catch(Exception ex) {
			ex.printStackTrace();
		}
	
	}
	
	private final List<Sessione> sessioni = new CopyOnWriteArrayList<>();
	
	private synchronized void entra(Sessione s) {
		int giocatore = universo.entra();
		try {
			s.benvenuto(giocatore);
		} catch(Exception exc) {
			universo.esce(giocatore);
			System.out.printf("Giocatore %d uscito dal gioco.", giocatore);
		}
		sessioni.add(s);
		System.out.printf("Giocatore %d entrato nel gioco.", giocatore);
	}
	
	private synchronized void esce(Sessione s) {
		sessioni.remove(s);
		universo.esce(s.giocatore());
		System.out.printf("Giocatore %d uscito dal gioco.", s.giocatore());
	}
	
}
