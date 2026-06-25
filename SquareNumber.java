import java.util.Scanner;
public class SquareNumber
{
    public static void main()
    {
        long n,d,c,nn;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number -");
        n=sc.nextInt();
        System.out.println(" ");
        while(n<=0)
        {
            System.out.println("Please enter a number greater than 0 -");
            n=sc.nextInt();
            System.out.println(" ");
        }
        c=0;        
        for(d=0;d<=n;d++)
        {
            if(d*d==n)
            {
                System.out.println("The entered number is "+n+", which is the square of "+d);
                System.out.println(" ");
                c=1;
                nn=(d-1)*(d-1);               
                System.out.println("The nearest perfect square less than the entered number is "+nn+", which is the square of "+(d-1));
                nn=0;
                nn=(d+1)*(d+1);
                System.out.println("The nearest perfect square greater than the entered number is "+nn+", which is the square of "+(d+1));                                
                break;                                
            }
        }
        if(c!=1)
        {
            System.out.println("The entered number is "+n+", it is not a perfect square");
            System.out.println(" ");
            c=0;                               
            for(nn=n-1;c<1;nn--)                
            {                    
                for(d=0;d<=nn;d++)
                {
                    if(d*d==nn)
                    {
                        System.out.println("The nearest perfect square less than the entered number is "+nn+", which is the square of "+d);
                        c=5;
                        break;                    
                    }                    
                }
            }                                                       
            System.out.println("The nearest perfect square greater than the entered number is "+((d+1)*(d+1))+", which is the square of "+(d+1));       
        }                       
    }
}    
