
/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class FixedDepositNIB
{   public static void main(String[] args){
    Scanner in= new Scanner(System.in);
    
    
    while ( true ){
        System.out.println("Enter your Principal Amount (in NRP) :");
        double p=in.nextDouble();
        System.out.println("Enter the duration of F.D. in years :");
        int years=in.nextInt();
        double months=years*12.0;
        System.out.println("Enter the annual rate ( 8-12 ):");
        double rate=in.nextDouble();
        double rate_month=(rate*0.01)/12.0; 
        double fee_rate=0.005;
       if( p<1000 ){
            System.out.println("ERROR :: Minimum deposit is : Rs.1000");
            System.out.println("Please Enter The Principal Amount >=1000");
            System.out.println("!!!!TRY AGAIN!!!!");
            System.out.println("-------------------------------------");
            continue;
        }
        else if(years>5.0){
            System.out.println("ERROR :: Maximum duration is : 5 years");
            System.out.println("Please Enter The Duration <=5.0");
            System.out.println("!!!!TRY AGAIN!!!!");
            System.out.println("-------------------------------------");
            continue;
        }
        else if ( rate<=8.0 || rate>=12.0){
            System.out.println("ERROR :: Valid Rate Is From 8.0 To 12.0");
            System.out.println("Please Enter Valid Rate");
            System.out.println("!!!!TRY AGAIN!!!!");
            System.out.println("-------------------------------------");
            continue;
        
        }
        else{  
            for(int i=1 ; i<=months ; i++){
                p=p+(p*rate_month);
            
            }
            System.out.println("Your maturity amount (before fee) is :"+p);
            double fee=(p*fee_rate);
            double final_amt=p-fee;
            System.out.println("Your Final Amount Is :"+final_amt);
            System.out.println("Do you want to run F.D. Program again ?? Enter (Y for yes/N for no)");
            
            char ch=in.next().charAt(0);
            if(ch == 'Y'){
                continue;
            
            }
            else{
                break;
            }
            
            
            
        
        }
    
    
    
    }
    System.out.println("-------------------------------------");
    System.out.println("!!!!!!PROGRAM TERMINATED!!!!!!");



}
}