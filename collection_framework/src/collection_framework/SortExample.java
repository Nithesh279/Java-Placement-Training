package collection_framework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortExample {

	public static void main(String[] args) {
		
		List<Integer> nums= new ArrayList<>();
		nums.add(23);
		nums.add(13);
		nums.add(56);
		nums.add(90);
		nums.add(34);
		
		Collections.sort(nums);
		System.out.println(nums);
		
		Collections.reverse(nums);
		System.out.println(nums);
		
		
	}

}
