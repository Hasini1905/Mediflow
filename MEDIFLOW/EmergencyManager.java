package MEDIFLOW;

import java.util.Collections;
import java.util.PriorityQueue;

public class EmergencyManager {

	PriorityQueue<Integer> emergencyQueue = new PriorityQueue<>(Collections.reverseOrder());

	public void addEmergency(int severity) {

		emergencyQueue.add(severity);
		System.out.println("Emergency Added (Severity " + severity + ")");
	}

	public void treatEmergency() {

		if (!emergencyQueue.isEmpty())
			System.out.println("Treating emergency severity: " + emergencyQueue.poll());
		else
			System.out.println("No emergency patients");
	}
}