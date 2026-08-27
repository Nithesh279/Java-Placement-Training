package collection_framework;

import java.util.TreeSet;

public class TreeSetExample {

	public static void main(String[] args) {
		
		TreeSet<Integer> nums=new TreeSet<>();
		// TreeSet follows Red-black tree
		nums.add(27);
		nums.add(45);
		nums.add(3);
		nums.add(2);
		nums.add(95);
		
		System.out.println(nums); // prints in sorted order
		nums.remove(3);
		System.out.println(nums);
		System.out.println(nums.floor(50)); // 50 vida nearby kammi value
		System.out.println(nums.ceiling(50)); //50 vida periya nearby value kudukum
		System.out.println(nums.contains(45));
		
		nums.clear();
		System.out.println(nums);
	}

}
