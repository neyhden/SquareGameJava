package me.neyhden.Unfolded;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyListener;
import java.util.Timer;
import java.util.TimerTask;



public class Character extends Drawable{

	Character(int x, int y, Color color) {
		super(x, y, color);	
		setLayer(2);
		setCharacterAt(this.getX(), this.getY(), this);
		thischar = this;

	}
	
	private boolean canMove = true;
	private static Timer timer = new Timer();
	private Character thischar;
	private boolean isDead = false;
	

	@Override public void draw(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		g2.setColor(getColor());
		g2.drawRect(getPxX(), getPxY(), getWidth(), getHeight());
		g2.fillRect(getPxX(), getPxY(), getWidth(), getHeight());
	}
	
	public void moveUp() {
		if (isBeingKilled(this.getX(), this.getY())) {
			setColor(Color.BLACK);

			canMove = false;
			return;
		}
		canMove = false;

		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(38);
				setLayer(3);

			}
		}, 20);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(35);
				Location.setBeingKilled(getX(), getY() - 1, true);
				setLayer(4);

			}
		}, 40);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(25);
				setLayer(5);

			}
		}, 60);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(15);
				setLayer(6);
				
			}
		}, 80);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(5);
				setLayer(7);
				
			}
		}, 100);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				removeCharacterAt(thischar.getX(), thischar.getY(), thischar);
				setPxY(getPxY() - 5);
				setHeight(5);
				setY(getY() - 1);
				} catch (Exception e) {}
			}
		}, 120);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() - 10);
				setHeight(15);
				setLayer(6);
			
			}
		}, 140);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() - 10);
				setHeight(25);
				setLayer(5);
			
			}
		}, 160);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() - 10);
				setHeight(35);
				setLayer(4);
			
			}
		}, 180);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				setPxY(getPxY() - 5);
				setHeight(40);
				setLayer(2);
				if (thischar == null) {
					return;
				}
				if (getCharacterAt(thischar.getX(), thischar.getY()) != null) {
					getCharacterAt(thischar.getX(), thischar.getY()).kill();
				}

				setCharacterAt(thischar.getX(), thischar.getY(), thischar);
				Location.setBeingKilled(getX(), getY(), false);
				
				
				if (Location.getTraceAt(getX(), getY()) == null) {
					new CharacterTrace(thischar);
				} else if (Location.getTraceAt(getX(), getY()).getColor() == getColor()) {
					Location.getTraceAt(getX(), getY()).kill();
				} else {
					Location.getTraceAt(getX(), getY()).kill();
					new CharacterTrace(thischar);
				}
				canMove = true;
				} catch (Exception e) {
					e.printStackTrace();
				}	
			}
		}, 200);
		
		
		
	}
	public void moveDown() {
		if (isBeingKilled(this.getX(), this.getY())) {
			setColor(Color.BLACK);

			canMove = false;
			return;
		}
		
		canMove = false;
		
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() + 2);
				setHeight(38);
				setLayer(3);

			}
		}, 20);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() + 3);
				setHeight(35);
				Location.setBeingKilled(getX(), getY() + 1, true);
				setLayer(4);

			}
		}, 40);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() + 10);
				setHeight(25);
				setLayer(5);

			}
		}, 60);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() + 10);
				setHeight(15);
				setLayer(6);
			
			}
		}, 80);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxY(getPxY() + 10);
				setHeight(5);
				setLayer(7);
				
			}
		}, 100);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				setPxY(getPxY() + 5);
				removeCharacterAt(thischar.getX(), thischar.getY(), thischar);
				setY(getY() + 1);
				setHeight(5);
				} catch (Exception e) {}
			}
		}, 120);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(15);
				setLayer(6);
				
			}
		}, 140);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(25);
				setLayer(5);
				
			}
		}, 160);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setHeight(35);
				setLayer(4);
			
			}
		}, 180);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				setHeight(40);
				setLayer(2);
				if (thischar == null) {
					return;
				}
				if (getCharacterAt(thischar.getX(), thischar.getY()) != null) {
					getCharacterAt(thischar.getX(), thischar.getY()).kill();
				}
	
				setCharacterAt(thischar.getX(), thischar.getY(), thischar);
				Location.setBeingKilled(getX(), getY(), false);
				if (Location.getTraceAt(getX(), getY()) == null) {
					new CharacterTrace(thischar);
				} else if (Location.getTraceAt(getX(), getY()).getColor() == getColor()) {
					Location.getTraceAt(getX(), getY()).kill();
				} else {
					Location.getTraceAt(getX(), getY()).kill();
					new CharacterTrace(thischar);
				}
				canMove = true;
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}, 200);
		
	}
	public void moveRight() {
		
		if (isBeingKilled(this.getX(), this.getY())) {
			setColor(Color.BLACK);

			canMove = false;
			return;
		}
		
		canMove = false;
		
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() + 2);
				setWidth(38);
				setLayer(3);

			}
		}, 20);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() + 3);
				setWidth(35);
				Location.setBeingKilled(getX() + 1, getY(), true);
				setLayer(4);

			}
		}, 40);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() + 10);
				setWidth(25);
				setLayer(5);

			}
		}, 60);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() + 10);
				setWidth(15);
				setLayer(6);
			
			}
		}, 80);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() + 10);
				setWidth(5);
				setLayer(7);
			
			}
		}, 100);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				setPxX(getPxX() + 5);
				setWidth(5);
				removeCharacterAt(thischar.getX(), thischar.getY(), thischar);
				setX(getX() + 1);
				} catch (Exception e) {}
			}
		}, 120);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(15);
				setLayer(6);
			
			}
		}, 140);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(25);
				setLayer(5);
			
			}
		}, 160);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(35);
				setLayer(4);
			
			}
		}, 180);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				setWidth(40);
				setLayer(2);
				if (thischar == null) {
					return;
				}
				if (getCharacterAt(thischar.getX(), thischar.getY()) != null) {
					getCharacterAt(thischar.getX(), thischar.getY()).kill();
				}
				setCharacterAt(thischar.getX(), thischar.getY(), thischar);

				Location.setBeingKilled(getX(), getY(), false);
				if (Location.getTraceAt(getX(), getY()) == null) {
					new CharacterTrace(thischar);
				} else if (Location.getTraceAt(getX(), getY()).getColor() == getColor()) {
					Location.getTraceAt(getX(), getY()).kill();
				} else {
					Location.getTraceAt(getX(), getY()).kill();
					new CharacterTrace(thischar);
				}
				canMove = true;
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}, 200);
	}
	public void moveLeft() {
		
		if (isBeingKilled(this.getX(), this.getY())) {
			setColor(Color.BLACK);

			canMove = false;
			return;
		}
		
		canMove = false;
		
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(38);
				setLayer(3);

			}
		}, 20);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(35);
				Location.setBeingKilled(getX() - 1, getY(), true);
				setLayer(4);

			}
		}, 40);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(25);
				setLayer(5);

			}
		}, 60);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(15);
				setLayer(6);
			
			}
		}, 80);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setWidth(5);
				setLayer(7);
			
			}
		}, 100);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				setPxX(getPxX() - 5);
				removeCharacterAt(thischar.getX(), thischar.getY(), thischar);
				setX(getX() - 1);
				setWidth(5); 
				} catch (Exception e) {
					
				}
			
			}
		}, 120);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() - 10);
				setWidth(15);
				setLayer(6);
			
			}
		}, 140);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() - 10);
				setWidth(25);
				setLayer(5);
			
			}
		}, 160);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() - 10);
				setWidth(35);
				setLayer(4);
		
			}
		}, 180);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				try {
				setPxX(getPxX() - 5);
				setWidth(40);
				setLayer(2);
				if (thischar == null) {
					return;
				}
				if (getCharacterAt(thischar.getX(), thischar.getY()) != null) {
					getCharacterAt(thischar.getX(), thischar.getY()).kill();
				}
				setCharacterAt(thischar.getX(), thischar.getY(), thischar);

				Location.setBeingKilled(getX(), getY(), false);
				if (Location.getTraceAt(getX(), getY()) == null) {
					new CharacterTrace(thischar);
				} else if (Location.getTraceAt(getX(), getY()).getColor() == getColor()) {
					Location.getTraceAt(getX(), getY()).kill();
				} else {
					Location.getTraceAt(getX(), getY()).kill();
					new CharacterTrace(thischar);
				}
				canMove = true;
			} catch (Exception e) {
				e.printStackTrace();
			}
			}
		}, 200);
		
		
	}
	
	
	public boolean getCanMove() {
		return canMove;
	}
	public void setCanMove(boolean canMove) {
		this.canMove = canMove;
	}
	public boolean isDead() {
		return isDead;
	}

	public void setDead(boolean isDead) {
		this.isDead = isDead;
	}

	public void kill() {
		
		isDead = true;
		canMove = false;
		Camera.removeToDraw(this);
		
		if (this instanceof Player) {
			Player p = (Player) this;
			for (KeyListener currentp : Camera.getFrame().getKeyListeners()) {
				if (currentp.equals(p)) {
					Camera.getFrame().removeKeyListener(currentp);
				}
			}
		}
		
		
		Location.removeCharacterAt(thischar.getX(), thischar.getY(), thischar);
		new KillEffect(thischar);
		thischar.setPxX(10000);
		thischar = null;

	} 
	
}
