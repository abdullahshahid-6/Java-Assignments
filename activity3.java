import java.util.*;

public class activity3 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
    String firstName;
String lastName;
        int age;
        double weight;

        System.out.println("Enter first name, last name, age, and weight separated by spaces:");
firstName = sc.next();
        lastName = sc.next();
    age = sc.nextInt();
        weight = sc.nextDouble();

    System.out.print("Name: " + firstName + " " + lastName);
        System.out.print(" Age: " + age);
System.out.print(" Weight: " + weight);
    }
}