package me.neyhden.Unfolded;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Timer;
import java.util.TimerTask;

public class KillEffect extends Drawable{
	KillEffect(Character p) {
		super(p.getX(), p.getY(), p.getColor());
		setLayer(2);
		setWidth(40);
		setHeight(40);
		
		setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
		
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() - 5); setPxY(getPxY() - 5); setHeight(getHeight() + 10); setWidth(getWidth() + 10);
			}
		}, 20);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setPxX(getPxX() - 4); setPxY(getPxY() - 4); setHeight(getHeight() + 8); setWidth(getWidth() + 8);
			}
		}, 40);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 240));
				setPxX(getPxX() - 4); setPxY(getPxY() - 4); setHeight(getHeight() + 8); setWidth(getWidth() + 8);
			}
		}, 60);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 220));
				setPxX(getPxX() - 3); setPxY(getPxY() - 3); setHeight(getHeight() + 6); setWidth(getWidth() + 6);
			}
		}, 80);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 200));
				setPxX(getPxX() - 3); setPxY(getPxY() - 3); setHeight(getHeight() + 6); setWidth(getWidth() + 6);
				tracewidth = 3;
			}
		}, 100);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 150));
				setPxX(getPxX() - 2); setPxY(getPxY() - 2); setHeight(getHeight() + 4); setWidth(getWidth() + 4);
			}
		}, 120);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 100));
				setPxX(getPxX() - 2); setPxY(getPxY() - 2); setHeight(getHeight() + 4); setWidth(getWidth() + 4);
			}
		}, 140);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 60));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
				tracewidth = 2;
			}
		}, 160);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 50));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);

			}
		}, 180);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 40));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
			}
		}, 200);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 30));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
				tracewidth = 1;
			}
		}, 220);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 20));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
			}
		}, 240);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 10));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
			}
		}, 260);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 5));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
			}
		}, 280);
		timer.schedule(new TimerTask(){
			@Override
			public void run() {
				setColor(new Color(getColor().getRed(), getColor().getGreen(), getColor().getBlue(), 0));
				setPxX(getPxX() - 1); setPxY(getPxY() - 1); setHeight(getHeight() + 2); setWidth(getWidth() + 2);
				thisef = null;
			}
		}, 300);
	}
	
	private static Timer timer = new Timer();
	private float tracewidth = 4;
	@SuppressWarnings("unused")
	private KillEffect thisef = this;
	
	@Override public void draw(Graphics a) {
		Graphics2D g = (Graphics2D) a;
		
		g.setColor(getColor());
		g.setStroke(new BasicStroke(tracewidth));

		g.drawRect(getPxX(), getPxY(), getHeight(), getWidth());


		
	} 
	
}
