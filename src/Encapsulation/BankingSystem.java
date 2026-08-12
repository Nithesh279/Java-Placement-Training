package Encapsulation;

public class BankingSystem {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(123456789,"Nithesh",10000,"Savings" );
        b1.deposit(5000);
        b1.withdraw(2000);
        b1.getDetails();
    }
}