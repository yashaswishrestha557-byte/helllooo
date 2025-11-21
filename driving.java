import java.util.Scanner;

/**
 * Write a description of class driving here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class driving
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        
        System.out.println("Enter age");
        int age=scan.nextInt();
        String canDrive=(age>=18)? "They can drive":"They can not drive";
        System.out.println(canDrive);
        
    }
}