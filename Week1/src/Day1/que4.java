package Day1;

public class que4 {
	public static void main(String[] args) {
		double a = 10;
		double b = 12;
		double c = 13;
		
		double s = (a+b+c)/2;
		double area = Math.sqrt(s*(s-a)*s*(s-b)*s*(s-c));
		System.out.println("Area is: " + area);
	}
}
