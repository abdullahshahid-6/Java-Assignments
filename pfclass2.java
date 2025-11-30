import java.util.*;

public class pfclass2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("\nBefore swapping: ");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);

        int c = a;
        a = b;
        b = c;

        System.out.println("\nAfter swapping: ");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);

        sc.close();
    }
}