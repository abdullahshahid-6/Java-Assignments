import java.util.*;

public class first_assignmemt {
    public static void main(String[] args) {
        System.out.println("java runing.....");
        Scanner input = new Scanner(System.in);

        // program no 1
        // System.out.print("ENTER YOUR DIVIDEND: ");
        // int dividend = input.nextInt();
        // System.out.print("ENTER YOUR DIVISOR: ");
        // int divisor = input.nextInt();
        // int remander = dividend % divisor;
        // int quotient = dividend / divisor;
        // System.out.print("your remander is; ");
        // System.out.println(remander);
        // System.out.print("your quotient is; ");
        // System.out.println(quotient);



        // program no 2
        // System.out.print("enter your frist numb: ");
        // int numb1 = input.nextInt();
        // System.out.print("enter your 2nd numb: ");
        // int numb2 = input.nextInt();
        // int numa;
        // System.out.println("numb1 = "+numb1);
        // System.out.println("numb2 = "+numb2);
        // numa = numb1;
        // numb1 = numb2;
        // numb2 = numa;
        // System.out.println("After swap the varibale's value");
        // System.out.println("numb1 = "+numb1);
        // System.out.println("numb2 = "+numb2);




        // System.out.print("enter your 1st numb: ");
        // int numb1 = input.nextInt();
        // System.out.print("enter your 2nd numb: ");
        // int numb2 = input.nextInt();
        // System.out.println("numb1 = " + numb1);
        // System.out.println("numb2 = " + numb2);
        // numb1 = numb1 + numb2;
        // numb2 = numb1 - numb2;
        // numb1 = numb1 - numb2;
        // System.out.println("After swap the varibale's value");
        // System.out.println("numb1 = " + numb1);
        // System.out.println("numb2 = " + numb2);





        // program no 4
        // int user_num = input.nextInt();
        // int ans = 0;
        // int fir_dig ;
        // while (user_num != 0) {
        // fir_dig = user_num % 10;
        // ans = ans * 10 + fir_dig;
        // user_num = user_num / 10;
        // }
        // System.err.println(ans);





        // program no 5
        // System.out.println("Enter one odd nutmber: ");
        // int odd = input.nextInt();
        // System.out.println("Enter one even number: ");
        // int even = input.nextInt();
        // odd = odd*3;
        // even = even*5;
        // int reults = odd + even ;
        // reults = 1000 - reults;
        // System.out.println(reults);



        // program no 6
        // System.out.println("Enter your hours for weeks and days: ");
        // int hours = input.nextInt();
        // int week = hours / 168;
        // int remin_hhours = hours % 168;     
        // int days = remin_hhours / 24;
        // System.out.println("your weeks "+week + " and days " + days+".");
        
        
        
        
        
        // program no 7.
        // System.out.println("enter you  distance for convert mile to kilomile: ");
        // double mail = input.nextInt();
        // double kiol = mail * 1.60934;
        // System.out.println(mail+" mail = "+kiol+" kilometar.");
             


        // program no 8
        // System.out.println("Enter 4 nuumber for calculates the sum, average and product");
        // int a = input.nextInt();
        // int b = input.nextInt();
        // int c = input.nextInt();
        // int d = input.nextInt();
        // int average = (a+b+c+d)/4;
        // int sum = a+b+c+d;
        // int product = a*b*c*d;
        // System.out.println("your sum is : "+sum);
        // System.out.println("your average is : "+average);
        // System.out.println("your product is : "+product);




        // prgram no 9
        // System.out.println("enter your age: ");
        // int age = input.nextInt();
        // int days = age*365;
        // int weeks =age*48;
        // System.out.println( age+" years = "+weeks+" weeks." );
        // System.out.println( age+" years = "+days+" days." );




        // program no 10
        // System.out.print("Enter your pertrol in litter");
        // int pertrol = input.nextInt();
        // int range = pertrol + pertrol;
        // System.out.println("your car averge in "+pertrol+" litter pertrol cover distance "+ range+" meter.");



        // program no 11
        // System.out.print("Enter total students: ");
        // int students = input.nextInt();
        // System.out.print("Enter fee per student: ");
        // int fee = input.nextInt();
        // int total_fee = students* fee;
        // System.out.println("total fee of this class is: " + total_fee);

        
        // // program no 12
        // System.out.print("Enter temprature in fahrenheit and converts  into Celsius degree: ");
        // int a = input.nextInt();
        // int b = ( (a - 32) * 5 ) / 9;
        // System.out.println("your tempuratre convert in Celsius degree is: "+b+" 'C");




        // program no 13
        System.out.print("enter number of diget sum:");
        int user_num = input.nextInt();
        int ans = 0;
        int fir_dig ;
        while (user_num != 0) {
        fir_dig = user_num % 10;
        ans = ans  + fir_dig;
        user_num = user_num / 10;
        }
        System.err.println(ans);





        // porgram no 14
        // System.out.println("enter five subject number: ");
        // int phy = input.nextInt();
        // int urd = input.nextInt();
        // int eng = input.nextInt();
        // int che = input.nextInt();
        // int math = input.nextInt();
        // int total= phy+urd+che+math+eng;
        // double persantage = ( (double) total/500)*100;
        // System.out.println("your total marks is "+total+" out of 500. and persantage is "+persantage+"%.");




    }
}

