package Tutorial;
import java.util.Stack;

public class StackExample {
	public static void main(String[] Args) {
		Stack<String> stackList = new Stack<String>();
		stackList.push("Apple");
		stackList.push("Ball");
		stackList.push("Cat");
		stackList.push("Dog");
		stackList.push("Ball");
		System.out.println(stackList);
		
		stackList.pop();
		
		System.out.println(stackList);
		
		System.out.println("Peek() returns: " + stackList.peek());
		
		stackList.peek();
		System.out.println(stackList);
	}
}
