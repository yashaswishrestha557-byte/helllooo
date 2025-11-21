
/**
 * Write a description of class watermonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class watermonitor
{
    public static void main(String[] args){
        int waterlevel=900;
        System.out.print("Current water level is "+waterlevel+" ");
        String message=(waterlevel>=1000)? "WARNING danger water level":"Water level is okay";
        System.out.print(message);
    }
}