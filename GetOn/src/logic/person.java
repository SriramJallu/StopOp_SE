package logic;

public class person {

	public person() {
		super();
	}

	public String viewRules() {
		Rules rules = new Rules();
		String rulesOut = rules.getRules();
		return rulesOut;
	}

	public int getStackSize(Stack stack) {
	    return stack.getStackSize();
	}

	public int getProgress(Player player) {
	    return player.getKmProgress();
	}

}