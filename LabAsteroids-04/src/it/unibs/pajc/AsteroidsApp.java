package it.unibs.pajc;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;

import it.unibs.pajc.controller.Controller;
import it.unibs.pajc.controller.ControllerLocale;
import it.unibs.pajc.controller.ControllerRemoto;
import it.unibs.pajc.model.Universo;
import it.unibs.pajc.view.PnlUniverso;

public class AsteroidsApp {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AsteroidsApp window = new AsteroidsApp();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	
	Universo universo = null;
	Controller controller;
	public AsteroidsApp() {
		//universo = new Universo(40, 25);
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		PnlUniverso pnl = new PnlUniverso();
		frame.getContentPane().add(pnl, BorderLayout.CENTER);
		
		
		//controller = new ControllerLocale(universo, pnl);
		try { 
			controller = new ControllerRemoto("localhost", 1234, pnl);
		} catch(Exception ex) {
			ex.printStackTrace();
		}
	}

}
