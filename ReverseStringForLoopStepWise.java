import java.util.Scanner;

public class ReverseStringForLoopStepWise {
    public static void main(String[] args) {
        //  add scanner fille to read input from user
        Scanner sc = new Scanner(System.in);

    
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        //  if user never entr any type of string then
        if (str.isEmpty()) {
            System.out.println("You entered an empty string. Nothing to reverse.");
            sc.close();
            return; //  this built in function use to exit the program
        }

        //  reversed string ko cary krna k lia blank variable 
        String reversed = "";

        //  by using forloop revesed 
        for (int i = str.length() - 1; i >= 0; i--) {
            // str.length function string ma mojood characters ko numberised kerta ha 
            char ch = str.charAt(i);

            // str.charAt() reversed charater ko empity varable save krna k lia 
            reversed = reversed + ch;
        }

        // to Print the final reversed string
        System.out.println("Reversed string: " + reversed);

        //  to Close the Scanner
        sc.close();
    }
}