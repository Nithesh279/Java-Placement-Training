package exceptionHandling;

class VotingSystem{
	static void signup(int age) {
		if(age<18)
			throw new ArithmeticException("Age is invalid");  // throw keyword throws an exception
		System.out.println("You can vote");
	}
	static int divide (int a,int b) throws ArithmeticException {
		if(b==0)
			throw new ArithmeticException("Cant divide by zero");
		return a/b;
	}
}

public class ThrowExample {

	public static void main(String[] args) {
		try {
//		VotingSystem.signup(15);
		VotingSystem.divide(10, 0);
	}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		System.out.println("Rest of the code...");

}
}
