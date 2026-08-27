package collection_framework;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class BankTokens {

    Deque<Integer> allTokens = new ArrayDeque<>();

    void getAllToken() {
        System.out.println(allTokens);
    }

    void addNewToken(int newToken) {
        allTokens.add(newToken);
    }

    int getNextToken() {
        return allTokens.peek();
    }

    void removeToken() {
        allTokens.poll();
        System.out.println("Token removed");
    }
}

public class TokenSystem {

    public static void main(String[] args) {

        BankTokens bt = new BankTokens();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n1. Add New Token");
            System.out.println("2. Display All Tokens");
            System.out.println("3. Display Next Token");
            System.out.println("4. Remove Token");
            System.out.println("5. Exit");

            System.out.println("Enter your choice");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                int token = sc.nextInt();
                bt.addNewToken(token);
                break;

            case 2:
                bt.getAllToken();
                break;

            case 3:
                System.out.println(bt.getNextToken());
                break;

            case 4:
                bt.removeToken();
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