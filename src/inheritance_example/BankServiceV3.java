package inheritance_example;

public class BankServiceV3 extends BankServiceV2 {

    void updateMobileNumber() {
        System.out.println("Mobile number updated...");
    }

    void applyForHomeLoan(long accNo, float loanAmount, int tenure) {
        System.out.println("Your home loan application is processing...");
    }

    void checkBalance(long accountNumber) {
        System.out.println("Balance checked for account: " + accountNumber);
    }
}