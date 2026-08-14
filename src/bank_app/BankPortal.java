package bank_app;
import java.util.*;

public class BankPortal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("1.Search Account  "+"2.Withdraw  "+"3.Login");
		System.out.println("Enter your choice");
		int choice=sc.nextInt();
		BankService service=new BankService();
		switch(choice) {
		case 1:
			System.out.println("Type acc no:");
			int accNo=sc.nextInt();
			try {
				service.searchAccount(accNo);
			} catch (AccountNotFoundException e) {
				e.getMessage();
			}
			break;
		case 2:
			System.out.println("Enter your amount");
			float amt=sc.nextFloat();
			try {
				service.withdraw(amt);
			} catch (InsufficientBalanceException | InvalidAmountException e) {
				e.getMessage();
			}
			break;
		case 3:
			System.out.println("Enter your cardNo and pin");
			int cardNo=sc.nextInt();
			int pin=sc.nextInt();
			try {
				service.login(cardNo, pin);
			} catch (InvalidPinException e) {
				// TODO Auto-generated catch block
				e.getMessage();
				break;
			}
		default:
			System.out.println("Invalid Choice");
		}
		

	}

}
