package logic;

public class SuperPlayer {

	protected String name;
	protected Boolean onBikeStatus;
	protected Boolean bulliedStatus;
	protected Boolean hasWind;

	public SuperPlayer(String name, String bool) {
		super();
		this.name = name;
		this.hasWind = Boolean.parseBoolean(bool);
	}

}