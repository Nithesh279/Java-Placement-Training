package collection_framework;

import java.util.Arrays;
import java.util.HashSet;

public class SetOperations {

	public static void main(String[] args) {
		
		HashSet<Integer> list1=new HashSet<>(Arrays.asList(101,104,103,102,107));
		HashSet<Integer> list2=new HashSet<>(Arrays.asList(102,101,108,111,201));
		
		HashSet<Integer> union=new HashSet<>(list1);
		union.addAll(list2); // creates list1 union list2
		System.out.println("Union"+union);
		
		HashSet<Integer> intersection=new HashSet<>(list1);
		intersection.retainAll(list2); // create list1 intersection list2
		System.out.println("Intersection"+intersection);
		
		HashSet<Integer> difference=new HashSet<>(list1);
		difference.removeAll(list2); // create list1 difference list2
		System.out.println("Difference"+difference);
		
		
		
	}

}
