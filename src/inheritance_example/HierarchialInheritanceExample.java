package inheritance_example;

import java.util.Scanner;

public class HierarchialInheritanceExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CreditCardSrevice c1 = new CreditCardSrevice();
        NetBankingService n1 = new NetBankingService();
        upi u1=new upi();

        System.out.println("1. Credit Card");
        System.out.println("2. Net Banking");
        System.out.println("3.UPI Service");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                c1.payWithCreditCard(908765, 1234);
                break;

            case 2:
                n1.payWithNetBanking(1234, 908765);
                break;
                
            case 3:
            	u1.payWithUPI(908765, 778899);
            

            default:
                System.out.println("Invalid choice");
        }
    }
}