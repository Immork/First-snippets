import java.util.Random;
public class Random2
{
    public static void main()
    {       
        Random rn=new Random();
        long l=rn.nextLong(0,200);
        long r=rn.nextLong(0,200);
        long t;
        System.out.println(l+"   "+r);
        if(l+r<199)
        {
            if(l<r)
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
            else if(l>r)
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
            else if(l==r)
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
        }               
        else 
        {
            if(l<r)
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
            else if(l>r)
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
            else if(l==r)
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
        }
        System.out.println(l+"   "+r);
    }
}