
/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class q7
{   public static void main(String[] args){
    Scanner in = new Scanner(System.in);
    
    boolean h=true;
    while ( h ){
    System.out.println("Enter your first number :");
    double a=in.nextDouble();
    System.out.println("Enter your second number :");
    double b=in.nextDouble();
    System.out.println("Enter the arithmetic opretaion u want to perform , choose from (+ , - , * ,/)");
    char car=in.next().charAt(0);
     if (car=='+'){
        System.out.println("Addition of two number is "+(a+b));
        
        }
     else if(car=='-'){
        System.out.println("Substraction of two number is "+(a-b));
        }
     else if(car=='*'){
        System.out.println("Multiplication of two number is "+(a*b));
        }
     else if(car=='/'){
        System.out.println("Division of two number is "+(a/b));
        }
    in.nextLine(); 
     System.out.println("Do you want to continue enter either Y/N :");
     char ch=in.next().charAt(0);
    if(ch=='Y'){
        
        continue;
    
    }
    else if(ch=='N'){
        System.out.println("THANKYOU...YOUR LOOP IS TERMINATED!!!!!");
        h=false;
    }
        
        
        
        
        }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    }
    





}