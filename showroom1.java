import java.util.Scanner; 
import java.time.LocalDate;

public class showroom1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to Royal showroom\nwhich car you want select number\nENTER\n1 for honda\n2 for szuki\n3 for kia\n4 for Tyota\n5 to contact manager for specfic car model");
        int n = sc.nextInt();
        if(n==1){
            System.out.println("YOU SELECTED HONDA\n which model you want\n 1 for city\n2 for Aspire\n3 for civic");
            int y = sc.nextInt();
            if(y==1) {
                System.out.println("you selected honda city\nits price is 80 lakh pkrs\n");
            } else if(y==2){
                System.out.println("you select aspire");
            } else{
                System.out.println("you select civic it price is 1 crore");
            }
        } else if(n==2){
            System.out.println("you selected szuki\nENTER\n1for alto\n2 for swift\n3 for cultus");
            int z = sc.nextInt();
            if(z==1) {
                System.out.println("you selected alto\nits price is 34 lakh pkrs\n");
            } else if(z==2){
                System.out.println("you select swift\nits price is 45 lakh\n");
            } else{
                System.out.println("you select cultus\nits price is 40 lakh\n");
            }
        } else if(n==3){
            System.out.println("you selected kia\nENTER\n1for kia sportage\n2 for kia stonic\n3 for picanto");
            int s = sc.nextInt();
            if(s==1) {
                System.out.println("you selected kia sportage \nits price is 80 lakh pkrs\n");
            } else if(s==2){
                System.out.println("you select stonic\nits price is 90 lakh\n");
            } else{
                System.out.println("you select picanto\nits price is 95 lakh\n");
            }
        } else if(n==4){
            System.out.println("you selected TYOTA\nENTER\n1for tyota corolla\n2 for fortuner\n3 for prado");
            int l = sc.nextInt();
            if(l==1) {
                System.out.println("you selected corolla \nits price is 80 lakh pkrs\n");
            } else if(l==2){
                System.out.println("you select fortuner\nits price is 1.5 crore\n");
            } else{
                System.out.println("you select prado\nits price is 1 crore\n");
            }
        } else {
            System.out.println("manager contact number 0300********\nfeel free to contact manager\nvisit garden town lahore royal showroom");
        }

    
        System.out.println("\n PAYMENT & CONFIRMATION SECTION ");
        System.out.println("Select Payment Method:\n1. Cash\n2. Bank Transfer\n3. Installments");
        int pay = sc.nextInt();

        String paymentMethod = "";
        if(pay == 1) paymentMethod = "Cash";
        else if(pay == 2) paymentMethod = "Bank Transfer";
        else if(pay == 3) paymentMethod = "Installments";
        else paymentMethod = "Unknown";

        System.out.println("You selected payment method: " + paymentMethod);

    
        System.out.println("\nThank you! Your booking is confirmed ");

        
        LocalDate deliveryDate = LocalDate.now().plusDays(7);
        System.out.println("Expected Delivery Date: " + deliveryDate);

        System.out.println("We will contact you soon for further details.\n--- Thank you for choosing Royal Showroom ---");
        
    }
}

