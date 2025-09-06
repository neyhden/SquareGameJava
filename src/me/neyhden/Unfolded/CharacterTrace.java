package me.neyhden.Unfolded;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class CharacterTrace extends Drawable{
	CharacterTrace(Character c) {
		super(c.getX(), c.getY(), c.getColor());
		
		setLayer(1);
		setPxX(getPxX());
		setPxY(getPxY());
		setHeight(40);
		setWidth(41);
		
		colorToDraw = new Color((getColor().getRed() + 255) / 2, (getColor().getGreen() + 255) / 2, (getColor().getBlue() + 255) / 2, 255);
		Location.setTraceAt(getX(), getY(), this);

		
	}

	

	@SuppressWarnings("unused")
	private CharacterTrace thist = this;
	private Color colorToDraw;

	@Override
	void draw(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		g2.setColor(colorToDraw);
		g2.fillRect(getPxX(), getPxY(), getWidth(), getHeight());
	}
	public void kill() {
		Camera.removeToDraw(this);
		Location.removeTraceAt(getX(), getY());
		thist = null;
	}

}
