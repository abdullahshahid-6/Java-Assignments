import java.util.*;

public class pfclass5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an even number: ");
        int even = sc.nextInt();

        System.out.print("Enter an odd number: ");
        int odd = sc.nextInt();

        int result = (even * 5) + (odd * 3);

        int difference = 1000 - result;

        System.out.println("\nCalculation:");
        System.out.println("Even * 5 = " + (even * 5));
        System.out.println("Odd * 3  = " + (odd * 3));
        System.out.println("Sum      = " + result);
        System.out.println("1000 - " + result + " = " + difference);

        sc.close();
    }
}