package Tutorials;

abstract class Bank{
	public abstract void getBalance();
}

class BankA extends Bank {
	public void getBalance() {
		System.out.println("Bank A Balance is $100.");
	}
}


class BankB extends Bank {
	public void getBalance() {
		System.out.println("Bank B Balance is $150.");
	}
}

class BankC extends Bank {
	public void getBalance() {
		System.out.println("Bank C Balance is $200.");
	}
}


public class Task2 {
	public static void main(String[] Args) {
		BankA a = new BankA();
		BankB b = new BankB();
		BankC c = new BankC();
		
		a.getBalance();
		b.getBalance();
		c.getBalance();
	}
}
