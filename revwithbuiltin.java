import java.util.*;

public class revwithbuiltin {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

    
        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        
        if (str.isEmpty()) {
            System.out.println("You entered an empty string. Nothing to reverse.");
            sc.close();
            return;
        }


        StringBuilder sb = new StringBuilder(str);

    
        sb.reverse();

        String reversed = sb.toString();

    
        System.out.println("Reversed string: " + reversed);

    
        sc.close();
    }
}