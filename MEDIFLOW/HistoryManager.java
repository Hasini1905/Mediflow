package MEDIFLOW;

import java.util.LinkedList;
import java.util.Stack;

public class HistoryManager {

	LinkedList<String> visitHistory = new LinkedList<>();
	Stack<String> undoStack = new Stack<>();

	public void addVisit(String visit) {

		visitHistory.add(visit);
		undoStack.push(visit);

		System.out.println("Visit Added");
	}

	public void displayHistory() {

		System.out.println("\nVisit History:");

		for (String v : visitHistory)
			System.out.println(v);
	}

	public void undoLastChange() {

		if (!undoStack.isEmpty())
			System.out.println("Undo: " + undoStack.pop());
		else
			System.out.println("Nothing to undo");
	}
}