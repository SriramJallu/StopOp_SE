package logic;

public class Person {

	protected String name;

	public Person() {
		super();
	}

	public void changeName(String name, Player player) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

}