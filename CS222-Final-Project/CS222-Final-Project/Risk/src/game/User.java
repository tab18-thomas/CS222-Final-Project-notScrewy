package game;

import java.util.Scanner;

public class User extends Player {

	
	
	
// Methods
	
	// This method takes the abstract Player method, 
	// and says what happens when its the user's turn
	/**
	 * Tells User how many troopCards they have, lets them place their troops,
	 * and lets them attack.
	 */
	public void doTurn() {
		System.out.println("It is now your turn!");
		Scanner input = new Scanner(System.in); // Input Scanner
		
		System.out.println("You have " + troopCards + " troop cards.\n"); 
		placeTroops(); 
		
		String command = ""; 
		while(!command.equals("n")) {
			while(!command.equals("y") && !command.equals("n")) {
				System.out.print("Do you want to attack a territory? (y/n): ");
				command = input.next().toLowerCase(); 
			}
			if (command.equals("y")) {
				attack();
				System.out.print("Do you want to attack a territory? (y/n): ");
				command = input.next().toLowerCase();
			}
		}
	}

	
	
	
	/**
	 * Asks User to indicate which Territory they want to attack from and
	 * which Territory they want to attack. Has a lot of code towards checking
	 * that those are valid inputs and, if not, requesting a new input.
	 */
	private void attack() {
		int territoryIndex = 0;
		System.out.println("\nYour Territories: \n" + getTerritoryIndices());
		System.out.println("Enter territory index to attack"
				+ " from (type -1 to cancel): ");
		territoryIndex = getIntInput();
		
		// this is essentially how the user can go back if they
		// accidently entered attack
		if (territoryIndex < 0) {
			return;
		}
		Territory attackFrom = null;
		

		// This loop will run until the user puts a valid index
		while(territoryIndex < 0 || territoryIndex >= territories.size()) {
			System.out.println("Invalid Index. Try Again: ");
			territoryIndex = getIntInput();
		}
		
		attackFrom = territories.get(territoryIndex);
		// This checks that if the territory is null
		// or if the territory has 1 troop
		while(attackFrom == null || attackFrom.numTroops < 2 || 
				attackFrom.borderingTerritories(this).size() == 0) {		
			
			
			attackFrom = territories.get(territoryIndex); 
			
			if (attackFrom.numTroops < 2) {
				System.out.println("This territory doesn't have enough troops"
						+ " to attack. You need 2 or more troops."
						+ " Enter a different index: ");
				territoryIndex = getIntInput(); 
				while(territoryIndex < 0 || territoryIndex > territories.size()) {
					// if a User discovers they cannot attack from anywhere, they can 
					// break out of the while loop
					if (territoryIndex < 0) {
						return;
					}
					else {
						System.out.println("Invalid Index. Try Again: ");
						territoryIndex = getIntInput();
					}
				}
				attackFrom = territories.get(territoryIndex);
			}
			
			// This is checking to make sure you don't already occupy all 
			// bordering territories of the territory you want to attack from
			if (attackFrom.borderingTerritories(this).size() == 0) {
				System.out.println("You occupy all of the bordering territories of "
						+ attackFrom.name + ". Pick another one: ");
				territoryIndex = getIntInput(); 
				while(territoryIndex < 0 || territoryIndex > territories.size()) {
					// if a User discovers they cannot attack from anywhere, they can 
					// break out of the while loop
					if (territoryIndex < 0) {
						return;
					}
					else {
						System.out.println("Invalid Index. Try Again: ");
						territoryIndex = getIntInput();
					}
				}
				attackFrom = territories.get(territoryIndex);
			}
			
		}
		
		System.out.println("Territories you can attack:\n"
				+ attackFrom.getBorderingTerritoryIndices(this) ); 
		
		System.out.println("Enter territory index to attack: ");
		territoryIndex = getIntInput(); 
		
		// this loop will run until the user puts a valid index in
		while(territoryIndex < 0 || territoryIndex > 
		attackFrom.borderingTerritories(this).size() - 1) { 
			System.out.println("Invalid Index. Try Again: ");
			territoryIndex = getIntInput();
		}
		
		Territory defending =
				attackFrom.borderingTerritories(this).get(territoryIndex);
		
		GameManager.attack(this, attackFrom, defending.occupier, defending);
	}
	
	
	
	/**
	 * Tells a User how many troops they have left to place, prompts them
	 * for a Territory where they would like to place troops, and prompts them
	 * for how many troops they wish to place there.
	 */
	private void placeTroops() {
		Scanner input = new Scanner(System.in); // Input Scanner
		System.out.println("Place troops on your territories.\n");
		while(troops > 0) {
			System.out.println("Troops Left: " + troops + "\n");
			System.out.println("Your territories:");
			int territoryIndex = 0;
			System.out.println(getTerritoryIndices()); 
			
			System.out.println("Enter territory index to place troops on: ");
		
			territoryIndex = getIntInput();
			while(territoryIndex < 0 || territoryIndex > territories.size()) {
				// this loop will run until the user puts a valid index in,
				// if the index is less than what they have or more than
				// what they have
				System.out.println("Invalid Index. Try Again: ");
				territoryIndex = getIntInput();
				}
			int troopsToPlace = 0;
			System.out.println("How many troops do you want to place?");
			troopsToPlace = getIntInput(); 
			 
			troopsToPlace = takeTroops(troopsToPlace); 
			
			while(troopsToPlace== -1) { 
				// this while loop keeps asking for a valid number 
				troopsToPlace = getIntInput(); 
				troopsToPlace = takeTroops(troopsToPlace); 
			}
			territories.get(territoryIndex).addTroops(troopsToPlace); 
		}
	}
	
	
	/**
	 * Asks User for an integer input and retries until they provide one.
	 * @return User input integer
	 */
	private int getIntInput() {
		Scanner input = new Scanner(System.in); // Input Scanner
		while(!input.hasNextInt()) {
			System.out.println("Please enter a number.");
			input.next();
		}
		return input.nextInt();
	}
	
	// Constructor
	public User(int playerNum) {
		super(playerNum);
	}
}
