package creatureCreator;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class TestChildCreature {
	@Test
	public void testChildCreatureGeneratedSuccessfully() {

	    Creature lion =
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        );

	    Creature tiger =
	        new Creature(
	            "Tiger",
	            400,
	            "Meat",
	            "Jungle",
	            60
	        );

	    ChildCreature child =
	        new ChildCreature(
	            lion,
	            tiger
	        );

	    assertNotNull(child.getName());
	    assertTrue(child.getWeight() > 0);
	    assertNotNull(child.getDiet());
	    assertNotNull(child.getHabitat());
	    assertTrue(child.getSpeed() > 0);
	    assertNotNull(child.getSpecialPower());
	}

    @Test
    void pickRandomVowels() {
        // vowels at indices 2 and 4
        assertEquals(4, ChildCreature.pickRandomVowel(1123, "dragon"));
        assertEquals(2, ChildCreature.pickRandomVowel(1654, "dragon"));
        assertEquals(2, ChildCreature.pickRandomVowel(3654, "dragon"));
        assertEquals(4, ChildCreature.pickRandomVowel(6765, "dragon"));
        assertEquals(4, ChildCreature.pickRandomVowel(24553, "dragon"));
    }
    
    @Test 
    void pickRandomVowelsWhileNegativeSeed() {
    	// vowels at indices 2 and 4
        assertEquals(4, ChildCreature.pickRandomVowel(-1123, "dragon"));
        assertEquals(2, ChildCreature.pickRandomVowel(-1654, "dragon"));
        assertEquals(2, ChildCreature.pickRandomVowel(-3654, "dragon"));
        assertEquals(4, ChildCreature.pickRandomVowel(-6765, "dragon"));
        assertEquals(4, ChildCreature.pickRandomVowel(-24553, "dragon"));
    }
    
    @Test 
    void pickRandomConsonants() {
    	// consonants at indices 0, 1, 3, and 5
        assertEquals(5, ChildCreature.pickRandomConsonant(1123, "dragon"));
        assertEquals(3, ChildCreature.pickRandomConsonant(1654, "dragon"));
        assertEquals(3, ChildCreature.pickRandomConsonant(3654, "dragon"));
        assertEquals(1, ChildCreature.pickRandomConsonant(6765, "dragon"));
        assertEquals(1, ChildCreature.pickRandomConsonant(24553, "dragon"));
    }
       
    @Test 
    void pickRandomConsonantsWhileNegativeSeed() {
        // consonants at indices 0, 1, 3, and 5
        assertEquals(5, ChildCreature.pickRandomConsonant(-1123, "dragon"));
        assertEquals(3, ChildCreature.pickRandomConsonant(-1654, "dragon"));
        assertEquals(3, ChildCreature.pickRandomConsonant(-3654, "dragon"));
        assertEquals(1, ChildCreature.pickRandomConsonant(-6765, "dragon"));
        assertEquals(1, ChildCreature.pickRandomConsonant(-24553, "dragon"));
    }
    
    @Test
    void pickedVowelShouldAlwaysBeVowelAndCorrect1() {

        int idx =
            ChildCreature.pickRandomVowel(
                0,
                "dragon"
            );

        char c = "dragon".charAt(idx);

        assertTrue("aeiou".indexOf(c) >= 0);  // checks if the selected vowel is in fact a vowel
        assertEquals('a', c);                 // check if that letter is a
    }
    
    @Test
    void pickedVowelShouldAlwaysBeVowelAndCorrect2() {

        int idx =
            ChildCreature.pickRandomVowel(
                0,
                "cat"
            );

        char c = "cat".charAt(idx);

        assertTrue("aeiou".indexOf(c) >= 0);  // checks if the selected vowel is in fact a vowel
        assertEquals('a', c);                 // check if that letter is a
    }
    
    @Test
    void pickedVowelShouldAlwaysBeVowelAndCorrect3() {

        int idx =
            ChildCreature.pickRandomVowel(
                0,
                "skyrider"
            );

        char c = "skyrider".charAt(idx);

        assertTrue("aeiou".indexOf(c) >= 0);  // checks if the selected vowel is in fact a vowel
        assertEquals('i', c);                 // check if that letter is i
    }
    
    @Test
    void pickedVowelShouldAlwaysBeVowelAndCorrect4() {

        int idx =
            ChildCreature.pickRandomVowel(
                0,
                "ironhide"
            );

        char c = "ironhide".charAt(idx);

        assertTrue("aeiou".indexOf(c) >= 0);  // checks if the selected vowel is in fact a vowel
        assertEquals('i', c);                 // check if that letter is i
    }
    
    @Test
    void pickedVowelShouldAlwaysBeVowelAndCorrect5() {

        int idx =
            ChildCreature.pickRandomVowel(
                0,
                "stormjaw"
            );

        char c = "stormjaw".charAt(idx);

        assertTrue("aeiou".indexOf(c) >= 0);  // checks if the selected vowel is in fact a vowel
        assertEquals('o', c);                 // check if that letter is o
    }
    
    @Test
    void pickedConsonantShouldAlwaysBeConsonantAndCorrect1() {

        int idx =
            ChildCreature.pickRandomConsonant(
                0,
                "dragon"
            );

        char c = "dragon".charAt(idx);

        assertTrue("aeiou".indexOf(c) < 0); // checks if selected letter is a consonant
        assertEquals('d', c);               // first consonant
    }

    @Test
    void pickedConsonantShouldAlwaysBeConsonantAndCorrect2() {

        int idx =
            ChildCreature.pickRandomConsonant(
                0,
                "cat"
            );

        char c = "cat".charAt(idx);

        assertTrue("aeiou".indexOf(c) < 0);
        assertEquals('c', c);
    }

    @Test
    void pickedConsonantShouldAlwaysBeConsonantAndCorrect3() {

        int idx =
            ChildCreature.pickRandomConsonant(
                0,
                "skyrider"
            );

        char c = "skyrider".charAt(idx);

        assertTrue("aeiou".indexOf(c) < 0);
        assertEquals('s', c);
    }

    @Test
    void pickedConsonantShouldAlwaysBeConsonantAndCorrect4() {

        int idx =
            ChildCreature.pickRandomConsonant(
                0,
                "ironhide"
            );

        char c = "ironhide".charAt(idx);

        assertTrue("aeiou".indexOf(c) < 0);
        assertEquals('r', c);
    }

    @Test
    void pickedConsonantShouldAlwaysBeConsonantAndCorrect5() {

        int idx =
            ChildCreature.pickRandomConsonant(
                0,
                "stormjaw"
            );

        char c = "stormjaw".charAt(idx);

        assertTrue("aeiou".indexOf(c) < 0);
        assertEquals('s', c);
    }
    
    
	 // ============================================
	 // 2 Letter Word + 2 Letter Word Tests
	 // Verify that combining two 2-letter words never crashes.
	 // ============================================
	
	 @Test
	 public void testOxAndAxDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Ox", "Ax")
	     );
	 }
	
	 @Test
	 public void testAnAndUpDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "An", "Up")
	     );
	 }
	
	 @Test
	 public void testGoAndDoDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Go", "Do")
	     );
	 }
	
	 @Test
	 public void testPiAndHiDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Pi", "Hi")
	     );
	 }
	
	 @Test
	 public void testMyAndByDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "My", "By")
	     );
	 }
	
	 // ============================================
	 // 3 Letter Word + 2 Letter Word Tests
	 // Verify that combining a 3-letter word and a
	 // 2-letter word never crashes.
	 // ============================================
	
	 @Test
	 public void testCatAndOxDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Cat", "Ox")
	     );
	 }
	
	 @Test
	 public void testDogAndAxDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Dog", "Ax")
	     );
	 }
	
	 @Test
	 public void testAntAndUpDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Ant", "Up")
	     );
	 }
	
	 @Test
	 public void testBatAndGoDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Bat", "Go")
	     );
	 }
	
	 @Test
	 public void testFoxAndDoDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Fox", "Do")
	     );
	 }
	
	 // ============================================
	 // 3 Letter Word + 5 Letter Word Tests
	 // Verify that combining a short word with a
	 // normal sized word never crashes.
	 // ============================================
	
	 @Test
	 public void testCatAndTigerDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Cat", "Tiger")
	     );
	 }
	
	 @Test
	 public void testDogAndEagleDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Dog", "Eagle")
	     );
	 }
	
	 @Test
	 public void testAntAndSharkDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Ant", "Shark")
	     );
	 }
	
	 @Test
	 public void testBatAndWhaleDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Bat", "Whale")
	     );
	 }
	
	 @Test
	 public void testFoxAndCobraDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Fox", "Cobra")
	     );
	 }
	 
	// ============================================
	// 4 Letter Word + 5 Letter Word Tests
	// Verify that combining a normal short word with
	// a normal sized word never crashes.
	// ============================================

	@Test
	public void testLionAndTigerDoNotCrash() {
	    assertDoesNotThrow(() ->
	        ChildCreature.combineWords(700, "Lion", "Tiger")
	    );
	}

	@Test
	public void testWolfAndEagleDoNotCrash() {
	    assertDoesNotThrow(() ->
	        ChildCreature.combineWords(700, "Wolf", "Eagle")
	    );
	}

	@Test
	public void testBearAndSharkDoNotCrash() {
	    assertDoesNotThrow(() ->
	        ChildCreature.combineWords(700, "Bear", "Shark")
	    );
	}

	@Test
	public void testHawkAndCobraDoNotCrash() {
	    assertDoesNotThrow(() ->
	        ChildCreature.combineWords(700, "Hawk", "Cobra")
	    );
	}

	@Test
	public void testToadAndWhaleDoNotCrash() {
	    assertDoesNotThrow(() ->
	        ChildCreature.combineWords(700, "Toad", "Whale")
	    );
	}
	
	
	///////////////////////////////////////////////////

	@Test
	 public void testAeouAndUoeaDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Aeou", "Uoea")
	     );
	}
	
	@Test
	 public void testWhyAndTigerDoNotCrash() {
	     assertDoesNotThrow(() ->
	         ChildCreature.combineWords(700, "Why", "Tiger")
	     );
	 }
	
	@Test
	public void testCombineWordsReturnsValidName() {

	    String result =
	        ChildCreature.combineWords(
	            700,
	            "Lion",
	            "Tiger"
	        );

	    assertNotNull(result);
	    assertFalse(result.isBlank());
	    assertTrue(result.length() >= 6);
	}  
	
	///
	///
	@Test
	public void testHabitatGenerationA() {

	    // Arrange
	    Creature parent1 =
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Air", // test varaible 
	            50 
	        );

	    Creature parent2 =
	        new Creature(
	            "Tiger",
	            400,
	            "Meat",
	            "Beach",
	            60
	        );

	    // Act
	    ChildCreature child =
	        new ChildCreature(
	            0,
	            parent1,
	            parent2
	        );

	    // Assert
	    assertEquals(
	        "Arctic",
	        child.getHabitat()
	    );
	}

	@Test
	public void testHabitatGenerationB() {

	    // Arrange
	    Creature parent1 =
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Barn", // test varaible 
	            50
	        );

	    Creature parent2 =
	        new Creature(
	            "Tiger",
	            400,
	            "Meat",
	            "Arctic",
	            60
	        );

	    // Act
	    ChildCreature child =
	        new ChildCreature(
	            0,
	            parent1,
	            parent2
	        );

	    // Assert
	    assertEquals(
	        "Beach",
	        child.getHabitat()
	    );
	}

	@Test
	public void testHabitatGenerationF() {

	    // Arrange
	    Creature parent1 =
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Forest",  // test varaible 
	            50
	        );

	    Creature parent2 =
	        new Creature(
	            "Tiger",
	            400,
	            "Meat",
	            "Arctic", 
	            60
	        );

	    // Act
	    ChildCreature child =
	        new ChildCreature(
	            0,
	            parent1,
	            parent2
	        );

	    // Assert
	    assertEquals(
	        "Forest",
	        child.getHabitat()
	    );
	}
	
	@Test 
	public void testNameDFGAnySeed7800000Combination() {
		 // Arrange
	    Creature parent1 =
	        new Creature(
	            "dfg",  // test varaible 
	            500,
	            "Meat",
	            "Forest",  
	            50
	        );

	    Creature parent2 =
	        new Creature(
	            "dfg",  // test varaible 
	            400,
	            "Meat",
	            "Arctic", 
	            60
	        );
	    
	    try {
	    	ChildCreature child =
	                new ChildCreature(
	                    7800000,
	                    parent1,
	                    parent2
	         );
	    }
	    catch (IndexOutOfBoundsException e) {
	    	fail("Seed 7800000 crashed: " + e.getMessage());
	    }
	    
	    assertTrue(true);	    
	}
}
