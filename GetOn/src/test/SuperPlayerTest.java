package test;

import junit.framework.TestCase;
import logic.SuperPlayer;

public class SuperPlayerTest extends TestCase {
	
	/**
	 * Method to test SuperPlayer creation
	 */
	public void testCreation() {
		SuperPlayer player = new SuperPlayer("Tom", "true");
		assertNotNull(player);
	}
}
