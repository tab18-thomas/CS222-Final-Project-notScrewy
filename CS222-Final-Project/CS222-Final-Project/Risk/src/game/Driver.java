package game;

public class Driver {
			
	public static void main(String[] args) {
		
		// gets the game ready to play
		GameManager.setUp();
		
		// plays the game
		while(GameManager.running) {
			GameManager.gameLoop();
		}
		
	}
	
	
}
	
