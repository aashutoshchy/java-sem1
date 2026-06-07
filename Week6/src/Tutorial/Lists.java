package Tutorial;

import java.util.ArrayList;

public class Lists {
	public static void main(String[] Args) {
		ArrayList<String> fruitlist = new ArrayList<>();
		
		System.out.println(fruitlist.isEmpty());
		System.out.println(fruitlist.size());
		
		fruitlist.add("apple");
		fruitlist.add("Mango");
		fruitlist.add("pear");
		fruitlist.add("apple");
		
		System.out.println("Fruit List: " + fruitlist);
		
		// System.out.println(fruitlist.isEmpty());
		// System.out.println(fruitlist.size());
		
		fruitlist.remove(1);
		System.out.println("After Fruit List: " + fruitlist);
		
		fruitlist.removeAll(fruitlist);
	}
}
