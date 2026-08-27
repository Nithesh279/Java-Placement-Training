package collection_framework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {
		
		Integer numsArr[]= {10,20,30,40,50};
		
		List<Integer> nums=new ArrayList<>();
//		nums.add(10); -> to add single value
//		nums.add(20);
//		nums.add(30);
		
		
		nums.addAll(Arrays.asList(numsArr)); // add multiple values at same time
//		System.out.println(nums); -> to print the elements
		
		
		for(Integer n:nums) {
			System.out.println(n); //-> one by one ah print panraku
		}
		
		
		System.out.println(nums.size());//-> default size of arrayList is 10
		
		
		System.out.println(nums.get(1));// -> to access single elements
		
		
		nums.remove(4);// -> to remove single element using index
		System.out.println(nums);
		

		nums.clear(); // -> to remove all elements but memory remains
		System.out.println(nums);
		
		Collections.sort(nums);
		
		
		
	}
}
