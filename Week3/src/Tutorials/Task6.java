package Tutorials;

class Triangle {
	double area;
	
	Triangle(double b, double h) {
		area = 1.0/2.0*b*h;
	}
}

public class Task6 {
	public static void main(String[] Args) {
		Triangle ar = new Triangle(4.2, 6.5);
		System.out.print(ar.area);
		
	}
}
