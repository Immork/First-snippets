import java.util.Random;
public class Random0 
{
    public static void main()
    {
        Random rn=new Random();
        long l=rn.nextLong(0,200);
        long r=rn.nextLong(0,200);
        System.out.println(l+"  "+r);
        while(l+r!=199)
        {
            l=rn.nextLong(0,200);
            r=rn.nextLong(0,200);
        }
        System.out.println(l+"  "+r);       
    }
}
