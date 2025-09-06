package me.neyhden.Unfolded;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Mainmenu {
	
	Mainmenu() {
		Menu menu = new Menu(2, 300, 200, Color.black, 400, 100, 50);
		menu.addOption(0, new MenuOption("DUEL", new Thread() {
			public void run() {
				new Duel();
				menu.delete();
			}
		}));
		menu.addOption(1, new MenuOption("QUIT", new Thread() {
			public void run() {
				System.exit(0);
				menu.delete();
			}
		}));
	}
	
	
}
