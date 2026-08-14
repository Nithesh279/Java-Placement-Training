package bank_app;

public class BankService {

	double currentBalance=35000;
	long nums[]= {10029,10002,1004,2030};
	
	void searchAccount(long accNo) throws AccountNotFoundException {
		boolean flag=false;
		for(long num:nums) {
			if(num==accNo) {
				System.out.println("Account Found");
				flag=true;
				break;
			}
		}
		if(!flag)
			throw new AccountNotFoundException("Account Not Found");
	}
	
	void withdraw(float amount) throws InsufficientBalanceException, InvalidAmountException{
		
		if(amount<=0)
			throw new InvalidAmountException("Amount must be > 0");
		
		if(amount>currentBalance)
			throw new InsufficientBalanceException("Insufficient Balance");
		
		currentBalance=currentBalance-amount;
	}
	
	void login(int cardNo,int pin) throws InvalidPinException {
		if(cardNo==12345678) {
			if(pin==2020)
				System.out.println("Login Successful");
			else
				throw new InvalidPinException("Incorrect Pin Number");
			
		}
		else {
			System.out.println("Card is invalid");
		}
	}
}
