package collection_framework;

public class AutoBoxingExample {
	public static void main(String[] args) {
		int num=10;
		
		Integer num2=Integer.valueOf(num); // converting primitive to wrapper class manually
		
		Integer num3=num; // auto boxing (BTS it calls valueOf())
		
		int num4=num2.intValue(); // it converts wrapper cls obj to primitive( manual)
		
		int num5=num2; // auto unboxing convert wrapper obj into primitive
	}
}
