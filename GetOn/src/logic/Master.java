package logic;

import java.util.Scanner;

public class Master {

	public static void changeName(Player player) {
		
		Scanner input = new Scanner(System.in);
		
		String newName;
		
		do {
			System.out.printf("Please enter new name for player %s:", player.getName());
			newName = input.nextLine().trim();
			if (newName.isEmpty()) {
				System.out.println("Name cannot be empty. Please enter a name:");
			}
		} while (newName.isEmpty());
		player.changeName(newName);
		System.out.println("Name updated successfully");
		
		player.changeName(newName);
		
		System.out.printf("Player name changed successfully to %s.", player.getName());
	}

	public Master() {
		super();
	}

}