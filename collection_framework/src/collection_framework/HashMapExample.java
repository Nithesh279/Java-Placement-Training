package collection_framework;

import java.util.HashMap;

public class HashMapExample {

	public static void main(String[] args) {
		
		HashMap<Integer, String> students=new HashMap<>();
		students.put(102, "Vishal");
		students.put(105, "Nithesh");
		students.put(109, "Hari");
		students.put(111, "Nikil");
		students.put(108, "Subash"); // new value replaces old value
		students.put(null,"HEHEHE"); // null key than first print agum
		students.put(null, "HAHAHAHA");
		students.put(119, null);
		students.put(121, null);
		
		System.out.println(students);
		System.out.println(students.get(108)); // gets value of this key
		
		students.remove(102);
		System.out.println(students);
		
		System.out.println(students.keySet()); // keys matum varum
		System.out.println(students.keySet().size());
		
		System.out.println(students.values());// values matum varum
		System.out.println(students.values().size());
		
		for(String s:students.values()) {
			System.out.println(s);
		}
		
		for(Integer key:students.keySet()) {
			System.out.println(key+"->"+students.get(key));
		}
		
		System.out.println(students.containsKey(119));
		


	}

}
