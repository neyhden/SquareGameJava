package me.neyhden.Unfolded;

public class Location {

	Location(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	private int x;
	private int y;
	private static Character[][] characterAt = new Character[25][15];
	private static boolean[][] beingKilled = new boolean[25][15]; 
	private static CharacterTrace[][] traceAt = new CharacterTrace[25][15];
	
	
	
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	public void setX(int newx) {
		x = newx;
		return;
	}
	public void setY(int newy) {
		y = newy;
		return;
	}
	public Location getLocation() {
		return this;
	}
	public static Character getCharacterAt(int x, int y) {
		return characterAt[x][y];
	}
	public static void setCharacterAt(int x, int y, Character c) {
		characterAt[x][y] = c;
	}
	public static void removeCharacterAt(int x, int y, Character c) {
		if (characterAt[x][y] == c) {
			characterAt[x][y] = null;
		}
	}
	public static Character[][] getCharacterAtArray() {
		return characterAt;
	}
	public static boolean isBeingKilled(int x, int y) {
		return beingKilled[x][y];
	}
	public static void setBeingKilled(int x, int y, boolean b) {
		beingKilled[x][y] = b;
	}
	public static void setTraceAt(int x, int y, CharacterTrace t) {
		traceAt[x][y] = t;
	}
	public static CharacterTrace getTraceAt(int x, int y) {
		return traceAt[x][y];
	}
	public static void removeTraceAt(int x, int y) {
		traceAt[x][y] = null;
	}
	public static void restart(int mapWidth, int mapHeight) {
		characterAt = null;
		traceAt = null;
		beingKilled = null;
		
		characterAt = new Character[mapWidth][mapHeight];
		traceAt = new CharacterTrace[mapWidth][mapHeight];
		beingKilled = new boolean[mapWidth][mapHeight];
		
		
	}
	
}
