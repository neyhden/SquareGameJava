package me.neyhden.Unfolded;

import java.awt.Dimension;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class Camera extends JPanel {

	private static Map<Integer, List<Drawable>> toDraw = new HashMap<Integer, List<Drawable>>();
//	private static List<Drawable> tracesToDraw = new ArrayList<Drawable>();
	private static int offsetX = 0;
	private static int offsetY = 0;

	private static JFrame f;
	private static Map<Integer, List<Drawable>> actualToDraw = new HashMap<Integer, List<Drawable>>();
	
//	private static List<Drawable> actualTracesToDraw = new ArrayList<Drawable>();
	
	
	private static Timer timer = new Timer();
	
	
	
	public Camera() {		
		setPreferredSize(new Dimension(1000, 600));
		startCamera();
	}
	
	public void startCamera() {
		f = new JFrame("Unfolded");

		
		f.getContentPane().add(this);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		f.pack();
		f.setLocationRelativeTo(null);
		f.setResizable(false);
		f.setVisible(true);
		
		
		


		timer.schedule(new TimerTask() {
			@Override
			public void run() {
				repaint();
			}
			
		}, 5, 10);

	}
	
	public void paintComponent(Graphics g) {

		super.paintComponent(g);
		
		for (int currentLayer = 0; currentLayer <= 20; currentLayer++) {
			if (!actualToDraw.containsKey(currentLayer)) {
				continue;
			}
//			if (currentLayer == 1) {
//
//				int el = actualTracesToDraw.size();
//				for (int a = 0; a < el; a++) {
//					if (actualTracesToDraw.size() - 1 < a) {
//						continue;
//					}
//					actualTracesToDraw.get(a).draw(g);
//				}
//
//				actualTracesToDraw = tracesToDraw;
//				continue;
//			}

			int le = actualToDraw.get(currentLayer).size();
			for (int current = 0; current < le; current++) {
					if (actualToDraw.get(currentLayer).size() < current) {
						continue;
					}
					try {
					if (actualToDraw.get(currentLayer).get(current) == null) {
						continue;
					}
					} catch (Exception e) {
						continue;
					}
					actualToDraw.get(currentLayer).get(current).draw(g);
			}

		} 

		timer.schedule(new TimerTask() {

			@Override
			public void run() {
				actualToDraw = toDraw;
				
			}
			
		}, 1);
	}

	
	public static void setOffsetX(int e) {
		offsetX = e;
	}
	public static void setOffsetY(int e) {
		offsetY= e;
	}
	public static int getOffsetX() {
		return offsetX;
	}
	public static int getOffsetY() {
		return offsetY;
	}
	public static void addToDraw(Drawable d) {
		if (toDraw.containsKey(d.getLayer())) {
	//		if (d.getLayer() == 1) {
	//			tracesToDraw.add(d);
	//			return;
	//		} else {
				toDraw.get(d.getLayer()).add(d);	
				return;
	//		}
		} else {
			toDraw.put(d.getLayer(), new ArrayList<Drawable>());
			toDraw.get(d.getLayer()).add(d);
		}
		
		
	
	}
	public static void removeToDraw(Drawable d) {
	//	if (d.getLayer() == 1) {
	//		tracesToDraw.remove(d);
	//	}
		int a = toDraw.size();
		for (int currentLayerhere = 0; currentLayerhere < a; currentLayerhere++) {
			if (toDraw.get(currentLayerhere) == null) {
				continue;
			}
			toDraw.get(currentLayerhere).remove(d);				
		}

	}
	public static Map<Integer, List<Drawable>> getToDraw() {
		return toDraw;
	}
	
	public static JFrame getFrame() {
		return f;
	}
}
