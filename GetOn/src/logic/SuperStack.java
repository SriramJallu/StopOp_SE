package logic;

import java.util.ArrayList;

public class SuperStack {

	protected ArrayList<Card> stack;

	public SuperStack() {
		super();
	}

	/**
	 * Method to initialize the stack and add the cards to it
	 */
	public void initializeStack() {
		// initialize KilometerCard to get its methods
		KilometerCard kilometerCard = new KilometerCard("FIVE");
		String[] valuesKM = kilometerCard.getPossibleValues();
		int[] amountKM = kilometerCard.getAmounts();
	
		// iterate through all values and add the amount of this value to the stack
		for (int i = 0; i < valuesKM.length; i++) {
			int times = amountKM[i];
			for (int j = 0; j < times; j++) {
				KilometerCard card = new KilometerCard(valuesKM[i]);
				stack.add(card);
			}
		}
	
		// initialize BullyCard to get its methods
		BullyCard bullyCard = new BullyCard("CROSSWIND");
		String[] valuesBully = bullyCard.getPossibleValues();
		int[] amountBully = bullyCard.getAmounts();
	
		// iterate through all values and add the amount of this value to the stack
		for (int i = 0; i < valuesBully.length; i++) {
			int times = amountBully[i];
			for (int j = 0; j < times; j++) {
				BullyCard card = new BullyCard(valuesBully[i]);
				stack.add(card);
			}
		}
	
		// initialize RepairCard to get its methods
		RepairCard repairCard = new RepairCard("BARRIER_OPEN");
		String[] valuesRepair = repairCard.getPossibleValues();
		int[] amountRepair = repairCard.getAmounts();
	
		// iterate through all values and add the amount of this value to the stack
		for (int i = 0; i < valuesRepair.length; i++) {
			int times = amountRepair[i];
			for (int j = 0; j < times; j++) {
				RepairCard card = new RepairCard(valuesRepair[i]);
				stack.add(card);
			}
		}
	
		// initialize StatusCard to get its methods
		StatusCard statusCard = new StatusCard("GET_ON");
		String[] valuesStatus = statusCard.getPossibleValues();
		int[] amountStatus = statusCard.getAmounts();
	
		// iterate through all values and add the amount of this value to the stack
		for (int i = 0; i < valuesStatus.length; i++) {
			int times = amountStatus[i];
			for (int j = 0; j < times; j++) {
				StatusCard card = new StatusCard(valuesStatus[i]);
				stack.add(card);
			}
		}
	}

	/**
	 * Method to return the stack size
	 * 
	 * @return stack size - int of the amount of cards in the stack
	 */
	public int getStackSize() {
		return stack.size();
	}

}