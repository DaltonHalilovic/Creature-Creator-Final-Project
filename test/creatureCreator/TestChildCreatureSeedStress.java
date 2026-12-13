package creatureCreator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestChildCreatureSeedStress {
	
	@Test
	public void testNameDFGAnySeedCombination() {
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
	    
	    boolean failed = false; 
	    for (long seed = 0; seed < 10_000_000; seed++) {
	    	
	        try {
	            ChildCreature child =
	                new ChildCreature(
	                    seed,
	                    parent1,
	                    parent2
	                );
	        }
	        catch (Exception e) {
	        	System.out.println("Seed that crashed: " + seed + "\n" + e.getMessage());
	        	failed = true;
	            
	        }
	    }
	    
	    if (failed) {
	    	fail("Seed that crashed: " + "check the console" + "\n");
	    }
	    else {
	    	assertTrue(true);
	    }
	}
}
