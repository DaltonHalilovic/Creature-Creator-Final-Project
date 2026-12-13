package creatureCreator;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.util.Scanner;


public class Main {
	
	/**
	 * This function attempts to clear the screen of the console
	 */
	public static void clearScreen() {
		for (int i = 0; i < 50; i++) {
		    System.out.println();
		}
	}

	/**
	 * Prompts the user to enter a series of values for a creature.
	 * Input validation is performed, and appropriate error messages are
	 * displayed if invalid data is entered. The program will continue
	 * prompting the user for the same field until a valid value is provided.
	 *
	 * @param scnr the scanner object used to receive user input
	 * @return a Creature object containing all information entered by the user
	 */
	public static Creature requestInformation(Scanner scnr) {
			
		Creature creature = new Creature();

		// Input validation logic is intentionally duplicated for each field.
		// While helper methods could reduce code size, each field has unique
		// prompts and validation behavior. Since this method is executed only
		// twice per program run and is not a performance bottleneck, additional
		// optimization would not provide a measurable resource benefit.
		
		// Name
		while (true) {
		    try {
		        System.out.print("Name                     : ");
		        creature.setName(scnr.nextLine()); 
		        break;
		    }
		    catch (IllegalArgumentException e) {
		        System.out.println(e.getMessage());
		        System.out.println();
		    }
		}

		// Weight
		while (true) {
		    try {
		        System.out.print("Weight (lbs)             : ");
		        creature.setWeight(Integer.parseInt(scnr.nextLine()));
		        break;
		    }
		    catch (NumberFormatException e) {
		        System.out.println("Weight must be a whole number.");
		        System.out.println();
		    }
		    catch (IllegalArgumentException e) {
		        System.out.println(e.getMessage());
		        System.out.println();
		    }
		}

		// Diet
		while (true) {
		    try {
		        System.out.print("What does it eat?        : ");
		        creature.setDiet(scnr.nextLine());
		        break;
		    }
		    catch (IllegalArgumentException e) {
		        System.out.println(e.getMessage());
		        System.out.println();
		    }
		}

		// Habitat
		while (true) {
		    try {
		        System.out.print("Where does it live in?   : ");
		        creature.setHabitat(scnr.nextLine());
		        break;
		    }
		    catch (IllegalArgumentException e) {
		        System.out.println(e.getMessage());
		        System.out.println();
		    }
		}

		// Speed
		while (true) {
		    try {
		        System.out.print("Running speed (mph)      : ");
		        creature.setSpeed(Integer.parseInt(scnr.nextLine()));
		        break;
		    }
		    catch (NumberFormatException e) {
		        System.out.println("Speed must be a whole number.");
		        System.out.println();
		    }
		    catch (IllegalArgumentException e) {
		        System.out.println(e.getMessage());
		        System.out.println();
		    }
		}
		
		return creature;
	}
 
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		final String bar = "=============================================================================";
		final String commonPadding = "         ";
		
		// Optimization: repeated separator and padding strings were stored in
		// constants and reused throughout the program. This reduces duplicate
		// static data, follows common sub-expression elimination,
		// and preserves the original program behavior.
		
		// display the header
		System.out.println(bar);
		System.out.println(" " + commonPadding + "Please Enter the Characteristics of Your First Creature" + commonPadding + "   ");
		System.out.println(bar);
		System.out.println();
		// asks the user for information for the first creature
		Creature firstCreature = requestInformation(scnr);
		
		
		// display the header
		clearScreen();
		System.out.println(bar);
		System.out.println(commonPadding + "Please Enter the Characteristics of Your Second Creature" + commonPadding + "   ");
		System.out.println(bar);	
		System.out.println();
		// asks the user for information for the first creature
		Creature secondCreature = requestInformation(scnr);
		
		
		// generates the hybrid creature based from the information the user provided. 
		ChildCreature hybridCreature = new ChildCreature(firstCreature, secondCreature);
		
		final int weight = hybridCreature.getWeight();
		final String diet = hybridCreature.getDiet();
		final String habitat = hybridCreature.getHabitat();
		final int speed = hybridCreature.getSpeed();
		final String power = hybridCreature.getSpecialPower();
		
		// Simple spinner animation that adds about 2000ms of delay.
		char[] spinner = {'/', '-', '|', '\\'};

		for (int i = 0; i < 20; i++) {
		    System.out.print("\r" + spinner[i % spinner.length]);
		    try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println();

			
		// display the hybrid creature's characteristics  screen
		
		// The hybridCreature object is automatically converted to a String
		// by calling its toString() method during concatenation.
		String message = "Your creature " + hybridCreature + " is ready!"; 
		
		// 75 is the total width of the header
		int padding = (75 - message.length()) / 2;
		
		System.out.println(bar);
		System.out.printf("%" + (padding + message.length()) + "s%n", message);
		System.out.println(bar);
	
		System.out.println();
		System.out.println("Weight    :  " + weight + " pounds");
		System.out.println("Diet      :  " + diet);
		System.out.println("Habitat   :  " + habitat);
		System.out.println("Speed     :  " + speed + " mph");
		System.out.println();
		System.out.println("Random Special Ability");
		System.out.println(power);	
		
		
		
		// Show confirmation pop-up with creature information and an egg icon.
		String popUpMessage =
			    "<html>" +
			    	    "<div style='width:250px'>" +
			    	    "<h2>🥚 Your creature " + hybridCreature + " is ready!</h2>" +
			    	    "<hr>" +
			    	    "<b>    Weight:</b> " + weight + " pounds<br>" +
			    	    "<b>    Diet:</b> " + diet + "<br>" +
			    	    "<b>    Habitat:</b> " + habitat + "<br>" +
			    	    "<b>    Speed:</b> " + speed + " mph<br><br>" +
			    	    "<b>    ✨ Special Ability</b><br>" + "<h1>    " + 
			    	    power + "</h1>" + 
			    	    "</div>" +
			    	    "</html>";
     	
		JFrame frame = new JFrame("🥚 Creature Generated");
		JLabel label = new JLabel(popUpMessage);

		frame.add(label);

		frame.setSize(350, 250);
		frame.setLocationRelativeTo(null); // center screen

		frame.setAlwaysOnTop(true);

		frame.setVisible(true);
	}
}

