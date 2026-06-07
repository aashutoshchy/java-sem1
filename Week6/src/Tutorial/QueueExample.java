package Tutorial;
import java.util.LinkedList;

public class QueueExample {
	public static void main(String[] Args) {
		LinkedList<Integer> num = new LinkedList<>();
		
		num.offer(5);
		num.offer(1);
		num.offer(3);
		num.offer(11);
		// num.push(99); It will add elements at index 0
		
		System.out.println(num);
		
		System.out.println("Using Peak(): "+ num.peek());
		
		num.poll();
		System.out.println(num);
	}
}
