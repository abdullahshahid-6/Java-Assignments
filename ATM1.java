import java.util.Scanner; // Import Scanner class to take input from user

public class ATM1 {      // Define a public class named ATM
    public static void main(String[] args) {     // Main method - program starts from here
        Scanner sc = new Scanner(System.in);    // Create Scanner object 'sc' to read input from keyboard
        int balance = 10000;             // Starting balance is set to 10,000
        int choice = 0;                 // Variable to store user's menu choice (initialized with 0)

        // Loop will keep running until user enters 4 (Exit)
        while (choice != 4) {
            // Display the menu options
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();    // Take user input and store it in 'choice'

            // If user chooses option 1 then Show balance
            if (choice == 1) {
                System.out.println("Balance = " + balance);

            // If user chooses option 2 then Deposit money
            } else if (choice == 2) {
                System.out.print("Enter deposit amount: ");
                int dep = sc.nextInt(); // Take deposit amount from user
                balance = balance + dep; // Add deposit amount to balance
                System.out.println("Deposited: " + dep);

            // If user chooses option 3 then Withdraw money
            } else if (choice == 3) {
                System.out.print("Enter withdrawal amount: ");
                int wd = sc.nextInt(); // Take withdrawal amount from user

                // Check if withdrawal amount is less than or equal to balance
                if (wd <= balance) {
                    balance = balance - wd; // Subtract withdrawal amount from balance
                    System.out.println("Withdrawn: " + wd);
                } else {
                    // If withdrawal amount is greater than balance
                    System.out.println("Not enough balance!");
                }

            // If user chooses option 4 then Exit the program
            } else if (choice == 4) {
                System.out.println("Thank you, goodbye!");

            // If user enters any other number then Invalid option
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
