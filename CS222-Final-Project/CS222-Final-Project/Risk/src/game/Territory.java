package game;

import java.util.ArrayList;

public class Territory {

// Fields
	
	public String name; // Name of territory
	
	public int numTroops;  // Number of troops on a territory,
	// always starts with one troop on it, handled by constructor
	
	public ArrayList<Territory> borderingTerritories;
	// A list of the bordering territories
	
	public Player occupier; // who occupies the territory
	
	
// Methods
	
	// Constructor
	/**
	 * Creates a territory with the chosen name and sets its numTroops = 1.
	 * Other fields should be handled separately.
	 * @param name
	 */
	public Territory(String name) {
		this.name = name;
		this.numTroops = 1;
	}

	//String 
	public String toString() {
		return "Territory: " + name + ", Number of Troops: "
	+ numTroops + ", Bordering Territories: " + getBorderingTerritories();
	}
	
	
	/**
	 * Adds the input number of troops to the territory.
	 * @param troops
	 */
	public void addTroops(int troops) {
		numTroops += troops; 
	}
	
	
	
	/**
	 * This method finds all the bordering Territories which are not occupied
	 * by the same Player to help us determine which Territories a Player may
	 * attack.
	 * @param excludePlayer should be the Player who occupies the Territory
	 * @return a list of the Territories the Player may attack
	 */
	public ArrayList<Territory> borderingTerritories(Player excludePlayer){
		ArrayList<Territory> territories
		= new ArrayList<Territory>(borderingTerritories); 
		// makes a copy of the list territories
		
		if(excludePlayer != null) { 
			for(Territory t : excludePlayer.territories) {
				if (territories.contains(t)) { 
					// if the territory is in the list of player's territories
					territories.remove(t); 
					// then the territory is removed from the list
				}
			}
		}
		return territories;
	}
	
	
	/**
	 * @return a comma-separated String of all the bordering Territories
	 */
	public String getBorderingTerritories() {
		String finalString = "";
		for(Territory t : borderingTerritories) {
			finalString += t.name + ", ";
		}
		return finalString;
	}
	
	// This method writes out the list of bordering territories
	// with the territory's index
	/**
	 * 
	 * @param excludePlayer should be the Player who occupies the Territory
	 * @return a String formatted to neatly display all the Territories
	 * a Player may attack, how many troops they have, and an index for the User
	 * to call each Territory by.
	 */
	public String getBorderingTerritoryIndices(Player excludePlayer) {
		String finalString = "";
		for(int i = 0; i < borderingTerritories(excludePlayer).size(); i++) {
			Territory t = borderingTerritories(excludePlayer).get(i);
			finalString += "Index: " + i + " " + t.name
					+ " - Troops: " + t.numTroops+ "\n";
		}
		return finalString;
	}
}
