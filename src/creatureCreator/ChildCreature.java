package creatureCreator;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a hybrid creature generated from two parent creatures.
 * A child creature inherits and combines characteristics from both parents,
 * including its name, traits, and a randomly assigned special power.
 */
public class ChildCreature extends Creature {
	
	private long seed;
	private Powers specialPower;                         // only allow to be one of the five special powers 
	private static final String[] HABITATS_LOOKUP = {    // habitats look up table 
	        "Arctic",      // A
	        "Beach",       // B
	        "Cave",        // C
	        "Desert",      // D
	        "Estuary",     // E
	        "Forest",      // F
	        "Grassland",   // G
	        "Highlands",   // H
	        "Island",      // I
	        "Jungle",      // J
	        "Karst",       // K
	        "Lake",        // L
	        "Mountain",    // M
	        "Nest",        // N
	        "Ocean",       // O
	        "Plains",      // P
	        "Quarry",      // Q
	        "Rainforest",  // R
	        "Swamp",       // S
	        "Tundra",      // T
	        "Underworld",  // U
	        "Valley",      // V
	        "Wetlands",    // W
	        "Xanadu",      // X
	        "Yard",        // Y
	        "ZenGarden"    // Z
	    };
	
	/**
	 * Creates a child creature using the specified seed and two parent creatures.
	 * The seed is used to generate a deterministic hybrid name, traits,
	 * and special power. Using the same seed and parent creatures will
	 * always produce the same child creature.
	 *
	 * @param seed The random seed used for creature generation.
	 * @param parent1 The first parent creature.
	 * @param parent2 The second parent creature.
	 */
	public ChildCreature(long seed, Creature parent1, Creature parent2) {
		super();
		
		this.seed = seed;
		
		// generated creature information based from the two parent creatures for parent1 and parent2	
	    this.setName(   generateName(   this.seed,        parent1.getName(),    parent2.getName()));
	    this.setWeight( generateWeight( this.seed + 13,   parent1.getWeight(),  parent2.getWeight()));
	    this.setDiet(   generateDiet(   this.seed + 100,  parent1.getDiet(),    parent2.getDiet()));
	    this.setHabitat(generateHabitat(this.seed + 1234, parent1.getHabitat(), parent2.getHabitat()));
	    this.setSpeed(  generateSpeed(  this.getWeight()));
		this.specialPower                                     = generateSpecial(this.seed);
	}
	
	/**
	 * Creates a child creature using the current system time as the seed.
	 * The child's characteristics are generated from the two parent creatures.
	 * Since the current time is used, each generated child creature is
	 * typically unique.
	 *
	 * @param parent1 The first parent creature.
	 * @param parent2 The second parent creature.
	 */
	public ChildCreature(Creature parent1, Creature parent2) {
	    this(System.currentTimeMillis(), parent1, parent2);
	}
	
	/**
	 * Finds a randomly selected vowel or consonant in a word based on the
	 * specified seed value. Returns -1 if the requested character type is not found.
	 */
	private static int pickRandomCharacter(long seed, String word, boolean vowels) {
	    ArrayList<Integer> indices = new ArrayList<>();

	    // Collect the indices of all matching vowels or consonants.
	    for (int i = 0; i < word.length(); i++) {
	        char c = word.charAt(i);

	        if (("aeiou".indexOf(c) >= 0) == vowels) {
	            indices.add(i);
	        }
	    }

	    // Return -1 if no matching character type exists.
	    if (indices.isEmpty()) {
	        return -1;
	    }

	    // Use the seed to deterministically select one of the matching indices.
	    return indices.get((int) (Math.abs(seed) % indices.size()));
	}
	
	
	/**
	 * Returns the index of a randomly selected vowel in the specified word.
	 * Returns -1 if the word contains no vowels.
	 *
	 * @param seed the seed used to deterministically select a vowel
	 * @param word the word to search for vowels
	 * @return the index of the selected vowel, or -1 if no vowels exist
	 */
	public static int pickRandomVowel(long seed, String word) {
	    return pickRandomCharacter(seed, word, true);
	}

	/**
	 * Returns the index of a randomly selected consonant in the specified word.
	 * Returns -1 if the word contains no consonants.
	 *
	 * @param seed the seed used to deterministically select a consonant
	 * @param word the word to search for consonants
	 * @return the index of the selected consonant, or -1 if no consonants exist
	 */
	public static int pickRandomConsonant(long seed, String word) {
	    return pickRandomCharacter(seed, word, false);
	}
	
	
	/**
	 * Combines portions of two parent creature names to create a hybrid name.
	 * The same seed and parent names will always produce the same generated name.
	 *
	 * @param seed The seed used to determine how the two names are combined.
	 * @param word1 The first parent creature's name.
	 * @param word2 The second parent creature's name.
	 * @return A hybrid name containing portions of both parent names.
	 */
	public static String combineWords(long seed, String word1, String word2) {
		Random rng = new Random(seed);
		int randomNum;
		int firstWordSplitIdx;
		int secondWordSplitIdx;
		
		// make each name only in lower case, with all hyphens and spaces removed from the words
		word1 = word1.toLowerCase().replace("-", "").replace(" ", "");
		word2 = word2.toLowerCase().replace("-", "").replace(" ", "");
		
		boolean decisionForProcess = rng.nextBoolean(); // Choose whether to split on a vowel or consonant.

		// Select split points for first and second words.
		randomNum = rng.nextInt();
		if (decisionForProcess) {
		    // Pick a random consonant from the first word.
		    firstWordSplitIdx = ChildCreature.pickRandomConsonant(randomNum, word1);
		}
		else {
		    // Pick a random vowel from the first word.
		    firstWordSplitIdx = ChildCreature.pickRandomVowel(randomNum, word1);
		}
		randomNum = rng.nextInt();
		if (!decisionForProcess) {
		    // Pick a random consonant from the second word.
		    secondWordSplitIdx = ChildCreature.pickRandomConsonant(randomNum, word2);
		}
		else {
		    // Pick a random vowel from the second word.
		    secondWordSplitIdx = ChildCreature.pickRandomVowel(randomNum, word2);
		}

		
		
		if (firstWordSplitIdx == -1) { // Use a random split point if no matching character was found.
		    firstWordSplitIdx = rng.nextInt(word1.length());
		}
		if (secondWordSplitIdx == -1) { // Use a random split point if no matching character was found.
		    secondWordSplitIdx = rng.nextInt(word2.length());
		}

		
		
		if (word1.length() <= 3) { // Enforce the minimum split location for the first word.
		    firstWordSplitIdx = Math.max(firstWordSplitIdx, 1);
		}
		else {
		    firstWordSplitIdx = Math.max(firstWordSplitIdx, 3);
		}

		
		
		if (word2.length() <= 3) { // Enforce the maximum split location for the second word.
		    secondWordSplitIdx = Math.min(secondWordSplitIdx, word2.length() - 1);
		}
		else {
		    secondWordSplitIdx = Math.min(secondWordSplitIdx, word2.length() - 3);
		}
		// split the words
		// creates xxxxL | ...
	    // creates ... | Lxxxx
		// merge spliced words to the final word
		return word1.substring(0, firstWordSplitIdx + 1).concat(word2.substring(secondWordSplitIdx));
	}
	
	/**
	 * Generates a name for the child creature by combining the names of
	 * both parents and capitalizing the first letter.
	 *
	 * @param seed the seed used for deterministic name generation
	 * @param name1 the first parent's name
	 * @param name2 the second parent's name
	 * @return the generated child name
	 */
	private String generateName(long seed, String name1, String name2) {
		String newName = combineWords(seed, name1, name2);
		newName = Character.toUpperCase(newName.charAt(0)) + newName.substring(1);
		return newName;
	} 
	
	/**
	 * Generates a weight for the child creature based on the weights of
	 * both parents. The generated weight is randomly selected between
	 * the 25th and 75th percentile of the parent weight range.
	 *
	 * @param seed the seed used for deterministic random generation
	 * @param weight1 the first parent's weight
	 * @param weight2 the second parent's weight
	 * @return the generated child weight
	 */
	private int generateWeight(long seed, int weight1, int weight2) {
		Random rng = new Random(seed);
		int newWeight;
		
		// Determine the lightest and heaviest parent.
		int minWeight = Math.min(weight1, weight2);
		int maxWeight = Math.max(weight1, weight2);
		
		 // Calculate the distance between the parent weights.
		int range = maxWeight - minWeight;
		
		// Restrict the child weight to the middle 50% of the range.
		int lowerBoundWeight  = (int) (minWeight + (25.0/100 * (range)));
	    int higherBoundWeight = (int) (minWeight + (75.0/100 * (range)));

	    // Generate a random weight in this 50% range.
		newWeight = rng.nextInt(higherBoundWeight - lowerBoundWeight + 1) + lowerBoundWeight;
    
		return newWeight;
	}

	/**
	 * Generates a habitat for the child creature by selecting one of the
	 * first letters from the parent habitats and mapping that letter to a
	 * predefined habitat list. The same seed will always produce the same
	 * habitat.
	 *
	 * For example:
	 * <pre>
	 * Savannah + Jungle
	 * ↓
	 * Randomly choose 'S' or 'J'
	 * ↓
	 * Lookup corresponding habitat
	 * ↓
	 * Swamp or Jungle
	 * </pre>
	 *
	 * @param seed the seed used for deterministic habitat generation
	 * @param habitatA the first parent's habitat
	 * @param habitatB the second parent's habitat
	 * @return the generated child habitat
	 */
	private String generateHabitat(long seed, String habitatA, String habitatB) {
		Random rng = new Random(seed);

		// randomly picks either the first letter in the habitatA or in habitatB
	    char selectedLetter;

	    if (rng.nextBoolean()) {
	        selectedLetter =
	            Character.toUpperCase(
	                habitatA.charAt(0)
	            );
	    }
	    else {
	        selectedLetter =
	            Character.toUpperCase(
	                habitatB.charAt(0)
	            );
	    }

	    // looks up the habitat with the correct first letter
	    int index = selectedLetter - 'A';

	    if (index < 0 || index >= ChildCreature.HABITATS_LOOKUP.length) {
	        return "Forest";
	    }
		
		// the habitat remains in a titled format
	    return ChildCreature.HABITATS_LOOKUP[index];
	}

	/**
	 * Randomly selects one of the parent diets for the child creature.
	 * The same seed will always produce the same selection.
	 *
	 * @param seed the seed used for deterministic random generation
	 * @param dietA the first parent's diet
	 * @param dietB the second parent's diet
	 * @return either {@code dietA} or {@code dietB}
	 */
	private String generateDiet(long seed, String dietA, String dietB) {
		Random rng = new Random(seed);
		boolean selectionOFDietA; 
		String newDiet;
		
		// Randomly decide whether the child inherits one of its parents' diets
		selectionOFDietA = rng.nextBoolean(); 
		if (selectionOFDietA) {
			newDiet = dietA;
		}
		else {
			newDiet = dietB;
		}
		
		// title case the new diet text
		newDiet = Character.toUpperCase(newDiet.charAt(0)) + newDiet.substring(1);
		return newDiet;
	}

	/**
	 * Calculates the child's speed based on its weight using a fixed
	 * energy constant. Heavier creatures will generally have lower
	 * speeds, while lighter creatures will generally have higher speeds.
	 *
	 * @param weight the weight of the creature
	 * @return the calculated speed of the creature
	 */
	private int generateSpeed(int weight) {
		// The speed is modeled after the kinetic energy equation, which describes 
		// a relationship between energy, mass,
	    // and velocity. The energy value is treated 
		// as a constant (1000.0) and is used only to model a relationship between the
	    // creature's weight and speed.

		return (int) Math.sqrt((2 * 1000.0) / weight);
	}
	
	/**
	 * Randomly selects a special power for the new creature using the provided seed.
	 * The same seed will always produce the same result.
	 *
	 * @param seed the seed used to initialize the random number generator
	 * @return a randomly selected {@code Powers} value
	 */
	private Powers generateSpecial(long seed) {
		Random rng = new Random(seed);
		
		// converts the enumeration of all possible special powers into a list
		Powers[] specialPowers = Powers.values();   
		
		// randomly picks one of the special powers in this list
		return specialPowers[rng.nextInt(specialPowers.length)];
	}
	
	// getters/setters
	/**
	 * Gets the special power for the new creature. 
	 * 
	 * @return a {@code String} text for this power
	 */
	public String getSpecialPower() {
		// format special powers to have a title text style and to a string used for the console
		String powerText = this.specialPower.name();              
		powerText = powerText.toLowerCase().replace("_", " ");;		

		String[] words = powerText.split(" ");
		StringBuilder result = new StringBuilder();

		for (String word : words) {
		    result.append(Character.toUpperCase(word.charAt(0)))
		          .append(word.substring(1).toLowerCase())
		          .append(" ");
		}

		powerText = result.toString().trim();
		
		return powerText; 
	}
	
	/**
	 * Sets the seed used for deterministic creature generation.
	 *
	 * @param seed the seed value to assign to this creature
	 */
	public void setSeed(long seed) {
	    this.seed = seed;
	}

	/**
	 * Returns the seed used to generate this creature.
	 *
	 * @return the seed value associated with this creature
	 */
	public long getSeed() {
	    return this.seed;
	}
}
