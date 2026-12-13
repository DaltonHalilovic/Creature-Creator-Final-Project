package creatureCreator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestCreature {
	@Test
	public void testConstructorStoresValues() {
	    Creature creature2 = new Creature(
	        "Lion",
	        500,
	        "Meat",
	        "Savannah",
	        50
	    );

	    assertEquals("Lion", creature2.getName());
	    assertEquals(500, creature2.getWeight());
	    assertEquals("Meat", creature2.getDiet());
	    assertEquals("Savannah", creature2.getHabitat());
	    assertEquals(50, creature2.getSpeed());
	}
	
	// ============================================
	// Name Validation Tests
	// ============================================

	@Test
	public void testValidNameAccepted1() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}
	
	@Test
	public void testValidNameAccepted2() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "T-Rex",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}
	
	@Test
	public void testValidNameAccepted3() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Sea Serpent",
	            500,
	            "Fish",
	            "Ocean",
	            50
	        )
	    );
	}
	
	@Test
	public void testNameRejected1() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}
	@Test
	public void testNameRejected2() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion123",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}
	
	@Test
	public void testNameRejected3() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion#$%",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}
	
	@Test
	public void testNameRejected4() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "   ",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}
	// ============================================
	// Weight Validation Tests
	// ============================================

	@Test
	public void testValidWeightAccepted1() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testValidWeightAccepted2() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            0,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testWeightRejected1() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            -1,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}

	// ============================================
	// Diet Validation Tests
	// ============================================

	@Test
	public void testValidDietAccepted1() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testValidDietAccepted2() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Blue Berries",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testValidDietAccepted3() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "T-Rex Meat",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testDietRejected1() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            500,
	            "",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testDietRejected2() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            500,
	            "1234",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testDietRejected3() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            500,
	            "%$#",
	            "Savannah",
	            50
	        )
	    );
	}

	// ============================================
	// Habitat Validation Tests
	// ============================================

	@Test
	public void testValidHabitatAccepted1() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            50
	        )
	    );
	}

	@Test
	public void testValidHabitatAccepted2() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Rain Forest",
	            50
	        )
	    );
	}

	@Test
	public void testValidHabitatAccepted3() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Deep-Ocean",
	            50
	        )
	    );
	}

	@Test
	public void testHabitatRejected1() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "",
	            50
	        )
	    );
	}

	@Test
	public void testHabitatRejected2() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "123",
	            50
	        )
	    );
	}

	@Test
	public void testHabitatRejected3() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "%$#",
	            50
	        )
	    );
	}

	// ============================================
	// Speed Validation Tests
	// ============================================

	@Test
	public void testValidSpeedAccepted1() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            0
	        )
	    );
	}

	@Test
	public void testValidSpeedAccepted2() {
	    assertDoesNotThrow(() ->
	        new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            120
	        )
	    );
	}

	@Test
	public void testSpeedRejected1() {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> new Creature(
	            "Lion",
	            500,
	            "Meat",
	            "Savannah",
	            -1
	        )
	    );
	}
}
