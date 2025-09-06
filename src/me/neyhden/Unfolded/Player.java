package me.neyhden.Unfolded;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Player extends Character implements KeyListener{

	Player(int x, int y, Color color, int up, int down, int right, int left) {
		super(x, y, color);
		
		this.up = up;
		this.down = down;
		this.right = right;
		this.left = left;
		
		Camera.getFrame().addKeyListener(this);


	}
	
	private boolean pressU = false;
	private boolean pressD = false;
	private boolean pressR = false;
	private boolean pressL = false;
	
	private int up;
	private int down;
	private int right;
	private int left;

	@Override
	public void keyTyped(KeyEvent e) {
		
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		
		if (e.getKeyCode() == up) {
			if (pressU == false) {
				pressU = true;
				if (getY() == 0 || getCanMove() == false) {
					return;
				}
				moveUp();
			}
		} else if (e.getKeyCode() == down) {
			if (pressD == false) {
				pressD = true;
				if (getY() == 14 || getCanMove() == false) {
					return;
				}
				moveDown();
			}
		} else if (e.getKeyCode() == right) {
			if (pressR == false) {
				pressR = true;
				if (getX() == 24 || getCanMove() == false) {
					return;
				}
				moveRight();

			}
		} else if (e.getKeyCode() == left) {
			if (pressL == false) {
				pressL = true;
				if (getX() == 0 || getCanMove() == false) {
					return;
				}
				moveLeft();

			}
		}
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		
		if (e.getKeyCode() == up) {
			pressU = false;
		} else if (e.getKeyCode() == down) {
			pressD = false;
		} else if (e.getKeyCode() == right) {
			pressR = false;
		} else if (e.getKeyCode() == left) {
			pressL = false;
		}
		
		
	}
	
	

}
