package collection_framework;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MaxheapExample {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> nums=new PriorityQueue<Integer>(Comparator.reverseOrder()); // to implement maxheap
		nums.add(23);
		nums.add(12);
		nums.add(8);
		nums.add(34);
		nums.add(4);
		nums.add(17);
		nums.offer(93); 
		System.out.println(nums);
		nums.poll();
		System.out.println(nums);
	}

}
