package Tutorials;

abstract class Vehicle {
	String brand;
	
	public void displayInfo() {
		System.out.println("Vehicle info are: ");
	}
	public abstract void speed();
}

class car extends Vehicle {
	public void methodInCar() {
		System.out.println("Method in car class...");
	}
	public void speed () {
		System.out.println("Car's speed is : 200kph");
	}
}

public class Main {
	public static void main(String[] args) {
		car byd = new car();
		byd.displayInfo();
		byd.methodInCar();
	}
}
