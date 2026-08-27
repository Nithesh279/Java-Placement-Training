package collection_framework;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetExample {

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
		
		Set<Integer> nums=new HashSet<>();
		nums.add(10);
		nums.add(20);
		nums.add(30);
		nums.add(40);
		nums.add(50);
		nums.add(40); // -> avoids duplicate
		
		System.out.println(nums); //  prints elements in bucket index order

		System.out.println(nums.size());
		
		System.out.println(nums.contains(50));
		// it hashes 50 -> gets bucket index -> goes to index -> check with equals()
		// if collision is there then it checks the multiple values present in same index while checking contains()
		
		nums.remove(40);
		System.out.println(nums); 
		
		String res=nums.toString();
		System.out.println(res);
		
		Iterator<Integer> it = nums.iterator(); // print using iterattor
		while (it.hasNext()) {
	           System.out.println(it.next());
	        }
		
		nums.clear();
		System.out.println(nums);
		 
		  
		  
		
		

		
		
	}

}
