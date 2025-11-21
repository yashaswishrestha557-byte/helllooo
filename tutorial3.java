
/**
 * Write a description of class tutorial3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tutorial3
{
    int agr;//instance varaible
    static int rtr;//static variable
    public static void main(String[] args){
        int age=18;//;pcal variable
        
        //<classnae> <variable> = new <class name>()
        
        tutorial3 t3= new tutorial3();//instance variable ko lagi
        
        System.out.println(rtr);
        System.out.println(t3.agr);
        
        //Implicit typecasting
        double db=age;
        System.out.println(db);
        
        byte aa=3;
        short ss=aa;
        System.out.println(ss);
        
        //Explicit typecasting
        double dbr=10.09;
        int itr=(int)dbr;
        System.out.println(itr);
        
        long ll=23;
        int itt=(int)ll;
        System.out.println(itt);
        
        
        //Exceptions
        short str=10;
        short sst=11;
        //short sum=str+sst;// short short sum garda int ma result auncha explicit
        short sum=(short)(sst+str);
        
        //maximum,minimum,bits,bytes
        System.out.println(Byte.MAX_VALUE);//MAX VALUE
        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.SIZE);//BITS
        System.out.println(Byte.BYTES);//BYTES
        
        //escape sequence
        System.out.println("hello\nworld");//for new line
        System.out.println("hamro\tnepal");//for tabls
        System.out.println("she said\"hi\"");//double quotation
        
        //unicode sequence
        System.out.println("\u2764");
        
    }
}