package MEDIFLOW;

public class Patient {

	int id;
	String name;
	int age;
	String condition;

	public Patient(int id, String name, int age, String condition) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.condition = condition;
	}

	public String toString() {
		return "ID: " + id + " Name: " + name + " Age: " + age + " Condition: " + condition;
	}
}