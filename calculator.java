import java.util.Scanner;

/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        
        System.out.println("enter");
        int num1=scan.nextInt();
        System.out.print("enter second number");
        int num2=scan.nextInt();
        
        System.out.println("Your first number is"+num1);
        System.out.println("Your second number is"+num2);
        
    }
}