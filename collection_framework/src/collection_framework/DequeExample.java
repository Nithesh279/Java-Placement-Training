package collection_framework;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeExample {

	public static void main(String[] args) {
		
		Deque<Integer> tokens=new ArrayDeque<>();
		tokens.add(30);
		tokens.offer(40);
		tokens.add(10);
		tokens.add(20);
		tokens.offerFirst(50); //adds first
		tokens.offerLast(70);// adds last
		System.out.println(tokens);
		tokens.poll();
		System.out.println(tokens);
		tokens.remove();
		System.out.println(tokens);
		System.out.println(tokens.peek());
		System.out.println(tokens.peekLast());
		System.out.println(tokens.contains(30));
		
	}

}
