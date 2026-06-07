package Tutorials;

interface Payment{
	int user = 500; //public static final
	void pay(double amt);
	void refund(double amt);
}

class Esewa implements Payment{
	public void pay(double amt) {
		System.out.print("Payment using Esewa: " + amt);
	}
	
	public void refund(double amt) {
		System.out.print("Refun from Esewa: " + amt);
	}
	
}

public class Task4 {
	public static void main(String[] Args) {
		Esewa user1 = new Esewa();
		user1.pay(500);
		
		user1.refund(100);
	}
}
 