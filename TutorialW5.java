
/**
 * Write a description of class TutorialW5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class TutorialW5
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    
    // FOR LOOP
    
   int sum=0;
    System.out.println("Enter your no :");
    int n=in.nextInt();
    for( int i=1 ; i<=n; i++){
        sum += i ;      
        
}
    System.out.println(sum);
    
    // WHILE LOOP
    
    int j = 1;
    while(j<=5){
        if (j==2){
            continue; // push the cursor to starting , therefore 2 gets skipped(have to increment or decrement before continue or else goes to infinite loop  
        }
        System.out.println(j);
        j++;   
    }


    // DO-WHILE LOOP
    
    do{
    
        System.out.println(j);
        j++;
        break ; // jump statement , jumps right after the loop is closed i.e exits the loop
    }while(j<=5);
    
    for (int a =1; a<=3 ; a++){//for matrix a11 a12 , a21 a22 , a31 a32(for row)
        for( int b = 1 ; b<=2 ; b++){//for column
            System.out.print("a: "+a+" b: "+b+ " ");
        
        }
    System.out.println();
    
    
    
    }
    
    
    
    
}
}