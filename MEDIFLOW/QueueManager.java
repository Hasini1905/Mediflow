package MEDIFLOW;

import java.util.LinkedList;
import java.util.Queue;

public class QueueManager {

	Queue<String> waitingQueue = new LinkedList<>();

	public void addToQueue(String name) {

		waitingQueue.add(name);
		System.out.println(name + " added to waiting queue");
	}

	public void servePatient() {

		if (!waitingQueue.isEmpty())
			System.out.println("Serving patient: " + waitingQueue.poll());
		else
			System.out.println("Queue Empty");
	}
}