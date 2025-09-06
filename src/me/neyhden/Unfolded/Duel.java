package me.neyhden.Unfolded;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class Duel implements KeyListener{
	Duel() {
		
		Random r = new Random();
		p1 = new Player(22, 7, new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255)), KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_RIGHT, KeyEvent.VK_LEFT);
		p2 = new Player(2, 7, new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255)), KeyEvent.VK_W, KeyEvent.VK_S, KeyEvent.VK_D, KeyEvent.VK_A);
		Camera.getFrame().addKeyListener(this);
		Location.restart(25, 15);
	}
	
	private Player p1;
	private Player p2;

	private static boolean isPressingEnter = false;

	@Override
	public void keyTyped(KeyEvent e) {}
	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
		
				
				if (p1 != null) {
					if (!p1.isDead()) {
						p1.kill();
						p1 = null;					
					}
				}
				if (p2 != null) {
					if (!p2.isDead()) {
						p2.kill();
						p2 = null;					
					}
				}
				
				Camera.getToDraw().clear();
				new Mainmenu();

				Camera.getFrame().removeKeyListener(this);
				
			
		} else if (e.getKeyCode() == KeyEvent.VK_ENTER) {
			if (isPressingEnter == false) {

			isPressingEnter = true;
			
			if (p1 != null) {
				if (!p1.isDead()) {
					p1.kill();
					p1 = null;					
				}
			}
			if (p2 != null) {
				if (!p2.isDead()) {
					p2.kill();
					p2 = null;					
				}
			}
			
			new Duel();
			Camera.getFrame().removeKeyListener(this);
			}
		} 
		
	}

	@Override
	public void keyReleased(KeyEvent e) {

		if (e.getKeyCode() == KeyEvent.VK_ENTER) {
			isPressingEnter = false;

		}
		
	}

}
