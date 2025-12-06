
/**
 * Write a description of class q9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class q9
{   public static void main(String[] args){
    Scanner in = new Scanner(System.in);
    
    System.out.println("Enter your number :");
    
    int num=in.nextInt();
    int m=0;
    while(num!=0){
        int r=(num%10);
        m=(m*10)+r;
        num=num/10;
        
        
    
    
    
    }
    System.out.println(m);


}
}