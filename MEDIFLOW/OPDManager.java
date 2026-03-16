package MEDIFLOW;

public class OPDManager {

	String[] opdSlots = new String[5];

	public void bookSlot(int index, String patientName) {

		if (index < 0 || index >= opdSlots.length) {
			System.out.println("Invalid Slot");
			return;
		}

		if (opdSlots[index] == null) {
			opdSlots[index] = patientName;
			System.out.println("Slot booked successfully");
		} else {
			System.out.println("Slot already occupied");
		}
	}

	public void displaySlots() {

		System.out.println("\nOPD Slots:");

		for (int i = 0; i < opdSlots.length; i++) {

			System.out.println("Slot " + i + " : " + (opdSlots[i] == null ? "Empty" : opdSlots[i]));
		}
	}
}