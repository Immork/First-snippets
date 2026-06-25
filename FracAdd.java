import java.util.Random;
import java.util.Scanner;
import java.lang.StringBuffer.*;
public class FracAdd 
{
    public static void main()
    {
        Scanner s =new Scanner(System.in);  
        
        System.out.println("Enter x");
        int x=s.nextInt();
        System.out.println("Enter n");
        int n=s.nextInt();
        pn=1;
        for(int i=1;i<=n;i++)
        {
            h=d=b=0;                        
        for(r=n+1;r>0;r++)                
        {                    
            h=0;
            for(d=1;d<r;d++)
            {
                if(r%d==0)
                {
                    h=h+1; 
                }                    
            }
            if(h==1)
            {
                System.out.println("The nearest prime number greater than the original number is "+r);
                b=b+69;/*Remove the '69', & replace it with '1', if you want to customize
                       the number of prime numbers you get above the entered number*/                 
            } 
            if(b==69)//And for that! remove the '69', & replace it with the required number of prime numbers you want
            {
                break;               
            } 
        }
        }
    }

    public void sampleMethod()
    {

    }
}

