package exceptionHandling;

public class ExceptionTypes {

	public static void main(String[] args) {
		int nums[]= {10,20,30,40};
		
//		System.out.println(nums[8]); -> ArrayOutOfBound
		String s="Computer";
		
//		System.out.println(s.charAt(15)); -> StringOutOfBound
		
		String str=null;
//	System.out.println(str.substring(4)); //->NullpointerException
		
		String value="abc";
		int rollno=Integer.parseInt(value);
//		System.out.println(rollno); ->NumberFormatException
		System.out.println("Rest of the code");
		
		
	}

}
