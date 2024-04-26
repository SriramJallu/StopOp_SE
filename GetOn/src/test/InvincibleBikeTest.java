package test;

import junit.framework.TestCase;
import logic.InvincibleBike;

public class InvincibleBikeTest extends TestCase {

    public void testGetMaterial() {
        // Create an InvincibleBike object with material "steel"
        InvincibleBike bike = new InvincibleBike("steel");
        
        // Test invincible steel bike creation
        assertNotNull(bike);
        
        // Check if the material is "steel"
        String target = "steel";
        String test = bike.getMaterial();
        
        assertTrue(target.equals(test));
    }
}