package exceptionHandling;

import java.util.Scanner;

public class FinallyExample {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two nums:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		try {
			System.out.println(a/b);
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		finally {  //-> edhavadhu resource open la irundha adhu inga close pananum
			System.out.println("Code Success");
			sc.close(); // -> we have to close the Db connectivity here
		}
	}
}
