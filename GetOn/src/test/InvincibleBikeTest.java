package test;

import junit.framework.TestCase;
import logic.InvincibleBike;

public class InvincibleBikeTest extends TestCase {

    public void testGetMaterial() {
        // Create an InvincibleBike object with material "steel"
        InvincibleBike bike = new InvincibleBike("steel");
        
        // Check if the material is "steel"
        assertEquals("steel", bike.getMaterial());
    }
}