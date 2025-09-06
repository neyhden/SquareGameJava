package me.neyhden.Unfolded;

import java.awt.Color;
import java.awt.Graphics;

abstract class Drawable extends Location{
	Drawable(int x, int y, Color color) {
		super(x, y);
		this.color = color;
		Camera.addToDraw(this);
	}

	private int pxX = super.getX()*40;
	private int pxY = super.getY()*40;
	private int layer = 0;
	private int width = 40;
	private int height = 40;
	private Color color;
	
	public void setPxX(int e) {
		pxX = e;
	}
	public void setPxY(int e) {
		pxY = e;
	}
	public int getPxX() {
		return pxX;
	}
	public int getPxY() {
		return pxY;
	}
	public int getLayer() {
		return layer;
	}
	public void setLayer(int l) {
		Camera.removeToDraw(this);
		layer = l;
		Camera.addToDraw(this);
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}
	public int getWidth() {
		return width;
	}
	public void setWidth(int width) {
		this.width = width;
	}
	public Color getColor() {
		return color;
	}
	public void setColor(Color color) {
		this.color = color;
	}
	abstract void draw(Graphics g);
}
