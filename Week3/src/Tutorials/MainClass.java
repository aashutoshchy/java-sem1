package Tutorials;

class Car{
	String color;
	double price;
}

public class MainClass {
	public static void main(String[] Args) {
		Car bmw = new Car();
		
		bmw.color = "Red";
		bmw.price = 999.123;
		
		System.out.println("Color of Car is " + bmw.color);
		System.out.println("Color of Car is " + bmw.price);
	}
}
