package collection_framework;

import java.util.*;

public class IteratorExample {

	public static void main(String[] args) {
		
		LinkedList<String> names=new LinkedList<>();
		names.add("Nithesh");
		names.add("Subashini");
		names.add("Uma");
		names.add("Vishal");
		
		Iterator<String> itr=names.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		

	}

}
