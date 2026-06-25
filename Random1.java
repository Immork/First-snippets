import java.util.Random;
public class Random1
{
    public static void main()
    {
        Random rn=new Random();
        long l=rn.nextLong(0,200);
        long r=rn.nextLong(0,200);  
        long t;
        System.out.println(l+"  "+r);
        if(l+r<199)
        {
            t=rn.nextInt(0,2);
            if(t==0)
            {
                l+=199-(l+r);
            }
            else 
            {
                r+=199-(l+r);
            }
        } 
        else 
        {
            t=rn.nextInt(0,2);
            if(t==0)
            {
                l=199-r;
            }
            else 
            {
                r=199-l;;
            }
        }
        System.out.println(l+"  "+r);
    }
}
