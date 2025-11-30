import java.util.*;

public class IFELE2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number;
        int choice;

        System.out.print("Enter a number: ");
        number = sc.nextInt();

        do {
            System.out.println("\nCurrent value: " + number);
            System.out.println("Choose an option:");
            System.out.println("1. Increment");
            System.out.println("2. Decrement");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                number++;
            } else if (choice == 2) {
                number--;
            } else if (choice == 3) {
                System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 3);

        System.out.println("Program ended. Final value: " + number);
        sc.close();
    }
}