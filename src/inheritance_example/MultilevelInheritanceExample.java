
		package inheritance_example;

		public class MultilevelInheritanceExample {

		    public static void main(String[] args) {

		        BankServiceV3 a = new BankServiceV3();

		       
		        a.deposit(1234567, 5000);
		        a.withdraw(1234567, 500);

		       
		        a.updateAccountDetails();
		        a.updateAadharNumber();
		        a.applyForPersonalLoan(1234567, 100000, 5);

		       
		        a.updateMobileNumber();
		        a.applyForHomeLoan(1234567, 500000, 10);
		        a.checkBalance(1234567);
		    }
}
