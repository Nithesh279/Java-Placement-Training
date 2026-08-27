package java_basics;
import java.util.*;
public class palindrome {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        ispal(num);
    }
    public static void ispal(int num) {
        int temp = num;
        int rev = 0;
        while (temp > 0) {
            int digit = temp % 10;
            rev = rev * 10 + digit;
            temp /= 10;
        }
        if (rev == num) {
            System.out.print("Palindrome number");
        } else {
            System.out.print("Not a palindrome");
        }
    }
}