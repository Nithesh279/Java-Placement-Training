package inheritance_example;

public class NetBankingService extends PaymentService {
	
	void payWithNetBanking(long cusomerID,long mobilenum) {
		super.sendOTP(mobilenum);
		System.out.println("Purchased with NetBanking"+ cusomerID);
	}
	
	

}
