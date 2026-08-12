package Encapsulation;

public class BankAccount {

    private long accountNumber;
    private String accountHolderName;
    private float balance;
    private String accountType;

    public BankAccount(long accountNumber, String accountHolderName, float balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public float getBalance() {
		return balance;
	}

	public void setBalance(float balance) {
		this.balance = balance;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	void deposit(float amount) {
	        balance = balance+amount;
	        System.out.println(amount + " deposited successfully.");
	    }

	void withdraw(float amount) {

	        if (amount<=balance) {
	            balance = balance-amount;
	            System.out.println(amount + " withdrawn successfully.");
	        } 
	        else {
	            System.out.println("Insufficient balance.");
	        }
	    }

	 void getDetails() {
	        System.out.println("Account Number:" + accountNumber);
	        System.out.println("Account Holder:" + accountHolderName);
	        System.out.println("Account Type:" + accountType);
	        System.out.println("Balance:" + balance);
	    }
	}

