package Tutorials;

abstract class Parent {
	public abstract void message();
}

class ChildClass1 extends Parent {
	public void message() {
		System.out.println("This is the first ChildClass.");
	}
}

public class Task1 {
	public static void main(String[] Args) {
		ChildClass1 child1 = new ChildClass1();
		child1.message();
	}
}
