package Tutorials;


class Numbers{
	private int num = 5;
	
	public int getNum() {
		return this.num;
	}
	
	public void setNum(int num) {
		this.num = num;
	}
	
}

public class Task7 {
	
	public static void main(String[] Args) {
		Numbers num1 = new Numbers();
		
		System.out.println(num1.getNum());
		num1.setNum(67);
		System.out.println(num1.getNum());
	}
}
