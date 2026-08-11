package inheritance_example;

public class CreditCardSrevice extends PaymentService{
	
	void payWithCreditCard(long mobile,long cardno) {
		super.sendOTP(mobile);
		System.out.println("Purchased with Credit Card"+cardno);
	}
	
}
