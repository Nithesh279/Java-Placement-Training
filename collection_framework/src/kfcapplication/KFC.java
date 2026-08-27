package kfcapplication;

import java.util.Scanner;

public class KFC {

    public static void main(String[] args) {

        OrderService os = new OrderService();
        Scanner sc = new Scanner(System.in);

        os.placeOrder(new order(101, 908765, "Fried Chicken"));
        os.placeOrder(new order(102, 90555765, "Burger"));
        os.placeOrder(new order(103, 908765455, "Chicken Wings"));

        int choice;

        do {

            System.out.println("\n1. Place Order");
            System.out.println("2. Remove Order");
            System.out.println("3. Show Next Order");
            System.out.println("4. Show All Orders");
            System.out.println("5. Exit");

            System.out.println("Enter choice");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("Enter order id");
                int n = sc.nextInt();

                System.out.println("Enter mobile number");
                long mobile = sc.nextLong();

                sc.nextLine();

                System.out.println("Enter order");
                String item = sc.nextLine();

                os.placeOrder(new order(n, mobile, item));

                System.out.println("Order placed successfully");
                break;

            case 2:
                os.removeOrder();
                System.out.println("Order removed successfully");
                break;

            case 3:
                order next = os.nextOrder();

                if (next == null) {
                    System.out.println("No orders available");
                } else {
                    System.out.println("Next Order: " + next);
                }
                break;

            case 4:
                os.showAllOrders();
                break;

            case 5:
                System.out.println("Execution terminated");
                break;

            default:
                System.out.println("Enter valid choice");
            }

        } while (choice != 5);

     
    }
}