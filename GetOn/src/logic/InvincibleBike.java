package logic;

/**
 * Represents an invincible bike that cannot be bullied.
 * Mainly for the purpose of the personal checklist A2.
 */
public class InvincibleBike {
	private String steel;
	
	/**
	 * Constructs a new invincible bike made of the material steel
	 * @param steel
	 */
	public InvincibleBike(String steel) {
		this.steel = steel;
	}
	
	
	/**
	 * Get material of invincible bike
	 * 
	 */
	public String getMaterial() {
		return steel;
	}
	

	
}
