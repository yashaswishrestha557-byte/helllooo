import java.util.Scanner;

/**
 * Write a description of class hello here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class hello
{
    public static void main (String[] args){
        Scanner scan = new Scanner (System.in);
        
        System.out.println("Enter first number:");
        int firstnum=scan.nextInt();
        
        System.out.println("Enter second number:");
        double secondnum= scan.nextDouble();
        
        scan.nextLine();
        System.out.println("what is your name");
        String name= scan.nextLine();
        
        System.out.println("My first number is "+ firstnum);
        System.out.println("My second number is "+secondnum);
        System.out.println("My name is "+name);
        

    }
    
    
    
}