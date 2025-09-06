package me.neyhden.Unfolded;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Menu extends Drawable implements KeyListener{
	
	Menu(int lenght, int x, int y, Color color, int width, int height, int space) {
		super(x, y, color);
		this.lenght = lenght;
		this.width = width;
		this.height = height;
		this.space = space;
		
		
		Camera.getFrame().addKeyListener(this);
	}

	private int selectedOption = 0;
	private int lenght;
	private MenuOption[] options = new MenuOption[2];
	private Menu tthis = this;
	private int width;
	private int height;
	private int space;
	

	@Override
	public void keyPressed(KeyEvent e) {
		
		if (e.getKeyCode() ==KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_W) {
			if (selectedOption == lenght - 1) {
				selectedOption = 0;
			} else {
				selectedOption++;
			}
		} else if (e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_S) {
			if (selectedOption == 0) {
				selectedOption = lenght - 1;
			} else {
				selectedOption--;
			}
		} else if (e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_SPACE) {
			options[selectedOption].run();
		}
		
	}
	
	@Override
	public void keyReleased(KeyEvent e) {}
	@Override
	public void keyTyped(KeyEvent e) {}
	
	public void addOption(int position, MenuOption option) {
		if (position > lenght) {
			return;
		} else {
			options[position] = option;
			return;
		}
	}
	
	public void delete() {
		Camera.getFrame().removeKeyListener(this);
		Camera.removeToDraw(this);
		tthis = null;
	}

	@Override
	void draw(Graphics g) {
		
		////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		Graphics2D g2 = (Graphics2D) g;
		try {
		if (options.length == 0) {
			return;
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		g2.setColor(getColor());
		for (int current = 0; current < lenght; current++) {
			if (current == selectedOption) {
				g2.setStroke(new BasicStroke(10));
			} else {
				g2.setStroke(new BasicStroke(3));
			}
			g2.drawRect(getX(), getY() + current * height + current * space, width, height);
			g2.setFont(new Font("SansSerif", Font.PLAIN, 40));
			g2.drawString(options[current].getName(), getX() + width / 2 - 40, getY() + current * space + current * height + height / 2 + 15);
		}
		
	}
	
}
