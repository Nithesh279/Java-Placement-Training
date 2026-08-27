package collection_framework;

import java.util.LinkedList;

public class LinkedListExample {

	public static void main(String[] args) {
		
		LinkedList<Integer> nodes=new LinkedList<>();
		
		nodes.add(12);
		nodes.add(34);
		nodes.add(40);
		nodes.add(30);
		nodes.addFirst(5); // list la first add panum
		nodes.addLast(90); // list la last la add panum
		nodes.add(2, 20); // middle la add panraku (index,element) 
		nodes.removeFirst();
		nodes.removeLast();
		
		System.out.println(nodes);
		
		
	}
}
