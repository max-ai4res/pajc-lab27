package it.unibs.pajc.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import it.unibs.pajc.model.Comandi;
import it.unibs.pajc.model.Fotogramma;

public class Sessione {
	
	private final Socket socket;
	private final ObjectOutputStream out;
	private final ObjectInputStream in;
	private int giocatore;
	private volatile Comandi comandi = Comandi.FERMO;

	public Sessione(Socket client) throws IOException {
		this.socket = client;
		this.out = new ObjectOutputStream(socket.getOutputStream());
		this.out.flush();
		this.in = new ObjectInputStream(socket.getInputStream());
	}

	public int giocatore() { return giocatore; }
	public Comandi comandi() { return comandi;	}

	
	public void ascolta() {
		try {
			while(true) {
				comandi = (Comandi) in.readObject();
			} 
		}catch(Exception ex) {
				ex.printStackTrace();
		}
	}

	public void invia(Fotogramma f) {
		try {
			out.writeObject(f);
			out.flush();
			out.reset();
		} catch(Exception ex) {
			try { socket.close(); } catch(IOException exi) {}
		}
		
	}
	
	public void benvenuto(int giocatore) {
		try {
			this.giocatore = giocatore;
			out.writeInt(giocatore);
			out.flush();
		} catch(IOException ex) {
			try { socket.close(); } catch(IOException exi) {}
		}
		
	}


}
