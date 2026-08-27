package collection_framework;

// idhu min heap tree
import java.util.PriorityQueue;

public class PriorityQueueExample {

	public static void main(String[] args) {
		PriorityQueue<Integer> nums=new PriorityQueue<>();
		nums.add(23);
		nums.add(12);
		nums.add(8);
		nums.add(34);
		nums.add(4);
		nums.add(17);
		nums.offer(93);  // idhum add than panum
		System.out.println(nums);
	//	nums.poll();// removes the minimum element
		nums.remove(12);
		//nums.remove() -> same as poll
		System.out.println(nums);
		
		

	}

}
