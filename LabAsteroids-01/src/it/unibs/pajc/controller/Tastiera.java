package it.unibs.pajc.controller;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.*;

import javax.swing.JComponent;

import it.unibs.pajc.model.Comandi;

public class Tastiera {
	private final Set<Integer> premuti = new HashSet<>();
	
	public Tastiera(JComponent c) {
		c.setFocusable(true);
		c.addKeyListener(new KeyAdapter() {
			@Override public void keyPressed(KeyEvent e) { premuti.add(e.getKeyCode()); }
			@Override public void keyReleased(KeyEvent e) { premuti.remove(e.getKeyCode()); }
		});
		
		c.addFocusListener(new FocusAdapter() {
			@Override public void focusLost(FocusEvent e) { premuti.clear(); }
		});
	}
	
	private boolean premuto(int... tasti) {
		for(int tasto: tasti) 
			if(premuti.contains(tasto))
				return true;
		return false;
	}
	
	public Comandi comandi() {
		double giro = 0;
		if(premuto(KeyEvent.VK_LEFT, KeyEvent.VK_A)) giro += 1;
		if(premuto(KeyEvent.VK_RIGHT, KeyEvent.VK_D)) giro -= 1;
		
		return new Comandi(giro, 
				premuto(KeyEvent.VK_UP, KeyEvent.VK_W), 
				premuto(KeyEvent.VK_SPACE));
	}
}
