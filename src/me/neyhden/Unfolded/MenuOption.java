package me.neyhden.Unfolded;

public class MenuOption {
	
	MenuOption(String name, Runnable r) {
	
		this.r = r;
		this.name = name;
		
	}
	private Runnable r;
	private String name;
	
	public void run() {
		r.run(); 
	}
	
	public String getName() {
		return name;
	}
	
}
