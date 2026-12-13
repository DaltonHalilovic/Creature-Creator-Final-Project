package creatureCreator;

/**
 * Represent a creature entered by the user.
 * Stores the creature's basic*characteristics,
 * including name, weight, diet, habitat, and speed.
 * */
public class Creature {
	private String name;    // this has to be some name has is 2 or more letters
	private int    weight;  // can't be negative 
 	private String diet;    // this has to be some diet
	private String habitat; // this has to be some name has is 2 or more letters
	private int    speed;   // can't be negative 
	
	/**
	* Creates a creature with the specified characteristics.
	* All provided values are validated through their corresponding setter methods.
	*
	* @param name The creature's name.
	* @param weight The creature's weight in pounds.
	* @param diet The creature's diet.
	* @param habitat The creature's habitat.
	* @param speed The creature's speed in miles per hour.
	* @throws IllegalArgumentException If any of the provided values are invalid.
	*/
	public Creature(String name, int weight, String diet, String habitat, int speed) {
		setName(name);
		setWeight(weight);
		setDiet(diet);
		setHabitat(habitat);
		setSpeed(speed);
	}
	
	/**
	 * Creates an empty creature (default constructor) with default values.
	 */
	public Creature() {}
	
	// getters
	public String getName() {return name;}

	public int getWeight() {return weight;}

	public String getDiet() {return diet;}
	
	public String getHabitat() {return habitat;}

	public int getSpeed() {return speed;}

    // setters
	/**
	 * Sets the creature's name.
	 *
	 * @param name the creature's name
	 * @throws IllegalArgumentException if the name is empty after trimming
	 *                                  surrounding whitespace, or contains
	 *                                  characters other than letters,
	 *                                  spaces, and hyphens
	 */
	public void setName(String name) {

	    name = name.strip();

	    if (!name.matches("[a-zA-Z -]+")) {
	        throw new InvalidTextException(
	            "Creature name"
	        );
	    }

	    if (name.length() < 2) {  // also checks whether the name is empty
	        throw new InvalidLengthException(
	            "Creature name",
	            2
	        );
	    }

	    this.name = name;
	}

	/**
	 * Sets the creature's weight.
	 *
	 * @param weight the creature's weight
	 * @throws IllegalArgumentException if weight is negative
	 */
	public void setWeight(int weight) {

	    if (weight < 0) {
	        throw new InvalidNumberException(
	            "Weight"
	        );
	    }

	    this.weight = weight;
	}

	/**
	 * Sets the creature's diet.
	 *
	 * @param diet the creature's diet
	 * @throws IllegalArgumentException if the diet is empty after trimming
	 *                                  surrounding whitespace, or contains
	 *                                  characters other than letters,
	 *                                  spaces, and hyphens
	 */
	public void setDiet(String diet) {

	    diet = diet.strip();

	    if (diet.isEmpty()) {
	        throw new InvalidLengthException(
	            "Diet",
	            1
	        );
	    }

	    if (!diet.matches("[a-zA-Z -]+")) {
	        throw new InvalidTextException(
	            "Diet"
	        );
	    }

	    this.diet = diet;
	}

	/**
	 * Sets the creature's habitat.
	 *
	 * @param habitat the creature's habitat
	 * @throws IllegalArgumentException if the habitat is empty after trimming
	 *                                  surrounding whitespace, or contains
	 *                                  characters other than letters,
	 *                                  spaces, and hyphens
	 */
	public void setHabitat(String habitat) {

	    habitat = habitat.strip();

	    if (!habitat.matches("[a-zA-Z -]+")) {
	        throw new InvalidTextException(
	            "Habitat"
	        );
	    }

	    if (habitat.length() < 2) { // also checks whether the name is empty
	        throw new InvalidLengthException(
	            "Habitat",
	            2
	        );
	    }

	    this.habitat = habitat;
	}

	/**
	 * Sets the creature's speed.
	 *
	 * @param speed the creature's speed
	 * @throws IllegalArgumentException if speed is negative
	 */
	public void setSpeed(int speed) {

	    if (speed < 0) {
	        throw new InvalidNumberException(
	            "Speed"
	        );
	    }

	    this.speed = speed;
	}
	
	// action methods 
	@Override
	public String toString() {return this.name;}
}
