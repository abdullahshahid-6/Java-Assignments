import java.util.*; 
public class  switch1{ 
public static void main(String[] args){ 
int number;  
Scanner input = new Scanner(System.in); 
System.out.print("Enter 1, 2, or 3: "); 
number = input.nextInt(); 
switch (number){ 
case 1: 
System.out.println("Assalamoalikum."); 
break; 

case 2: 
System.out.println(" Hello."); 
break; 
case 3: 
System.out.println(" Welcome."); 
break; 
default: 
System.out.println("That's not 1, 2, or 3!"); 
} 
} 
} 