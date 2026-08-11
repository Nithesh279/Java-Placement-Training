package inheritance_example;

public class upi extends PaymentService  {
	   void payWithUPI(long mobile, long upiId) {
	        super.sendOTP(mobile);
	        System.out.println("Purchased with UPI: " + upiId);
}
}
