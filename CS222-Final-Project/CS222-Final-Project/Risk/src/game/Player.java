package game;

import java.util.ArrayList;
import java.util.Scanner;

public abstract class Player {

// Fields
	public int playerNum; // This is the number and order of players, 1-5
	
	// This is the list of the specific player's territories
	ArrayList<Territory> territories; 
	
	int troopCards; // Number of troop cards each player has
	int troops; // number of troops the player has available to place on a territory
	public String playerName; // name of the player
	
	
// Methods
	// Constructor
	public Player(int playerNum) {
		this.playerNum = playerNum;
		territories = new ArrayList<>();
		troopCards = 0;
		if(playerNum == 0) {
			Scanner input = new Scanner(System.in); // input Scanner for playerName
			System.out.println("Enter your name.");
			playerName = input.next();
		}
		else {
			playerName = "Player " + (playerNum + 1); 
		}
	}
	
	// This method lets you add territories to the player's list of territories
	/**
	 * Adds the Territory parameter t to a Player's list of Territories.
	 * @param t the Territory to add
	 */
	public void addTerritory(Territory t) {
		territories.add(t); 
		t.occupier = this;  // changes who the Territory's occupier is
	}
	
	// This method removes territories from a player's list of territories
	/**
	 * Removes the Territory parameter t from a Player.
	 * @param t the Territory to remove
	 */
	public void removeTerritory(Territory t) {
		territories.remove(t);
	}
	
	// This method adds troop cards to the player's inventory
	/**
	 * Gives a Player the specified number of troopCards.
	 * @param amount the number of troopCards to grant.
	 */
	public void addTroopCards(int amount) {
		troopCards += amount; 
	}
	
	
	
	/**
	 * Method that trades 3 troop cards for 5 troops.
	 */
	public void removeTroopCards() {
		troopCards -= 3; // Removes some troop cards
		troops += 5; // and exchanges them for troops
		System.out.println(playerName + " traded 3 troop cards for 5 troops.");
	}
	
	
	// Abstract method that tells us what happens when its a player's turn
	public abstract void doTurn(); 
	
	
	// This method writes out each territory and its troops
	/**
	 * 
	 * @return a comma-separated string of all the territories the player occupies
	 * and the number of troops on it
	 */
	public String getTerritories() {
		String finalString = "";
		for(Territory t : territories) {
			finalString += t.name + ": "+ t.numTroops + ", ";
		}
		return finalString;
	}
	
	
	
	
	/**
	 * 
	 * @return A string that has been formatted to indicate for each territory
	 * a player owns an index that they may refer it with and how many troops
	 * they have on it.
	 */
	public String getTerritoryIndices() {
		String finalString = "";
		for(int i = 0; i< territories.size(); i++) {
			finalString += "Index: "+i +" " +territories.get(i).name
					+ " - Troops: "+ territories.get(i).numTroops + "\n";
		}
		return finalString;
	}
	
	
	
	
	
	// This method is taking the amount of troops you want to place
	// and making sure you have enough troops to place that certain number
	/**
	 * Intakes the number of troops a Player wishes to place and checks that this
	 * number is valid (you cannot attempt to place more troops than you have and
	 * you can also not attempt to place a negative number of troops).
	 * 
	 * If the choice is valid, removes the number of troops the Player wants to 
	 * place from their available troops.
	 * @param troops the number of troops the Player wishes to place
	 * @return either the number of troops the Player wishes to place (if valid)
	 * or -1 (if invalid)
	 */
	public int takeTroops(int troops) {
		if (troops < 0) {
			return -1; // we don't want shenanigans with Players attempting
			// to cause one Territory to have -1000 troops and another have +1000
			// returning -1 tells the game this was an invalid choice
		}
		// the number of troops you can place should lie between 0 and your total
		// available number, inclusive on both ends
		else if(troops <= this.troops) { 
			this.troops -= troops;
			return troops; 
		}
		System.out.println("You only have: " + this.troops+ ". Pick a lower number.");
		return -1; // This number is returned to show it was an invalid choice
	}
	
}
