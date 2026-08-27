package collection_framework;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashsetExample {

	public static void main(String[] args) {
		/*
		 * Default capacity=16
		 * threshold=current capacity*0.75 -> when should the hashset grow 
		 * new capacity=current capacity*2
		 * Lazy creation -> first value add pana than memory create agum
		 * collision can take place if 2 elements have same bucket index
		 * to handle collision multiple elemnts are stored in same index maintaning a likedlist 
		 * if more than 8 elemnts are there in same index then it forms as a tree
		 */
		
		Set<Integer> nums=new LinkedHashSet<>();
		nums.add(10);
		nums.add(20);
		nums.add(30);
		nums.add(40);
		nums.add(50);
		
		System.out.println(nums);//prints in the given order

	}

}
