import java.util.*;
public class PrimeNumber
{
    public static void main()
    {
        long n,d,h,r,b;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number -");        
        n=sc.nextLong();
        System.out.println(" ");
        while(n<=1)
        {
            System.out.println("Please enter a number greater than 1 :");
            n=sc.nextLong();
            System.out.println();
        }
        h=0;

        for(d=1;d<n;d++)
        {
            if(n%d==0)
            {
                h++;                        
            }                    
        }
        if(h==1)
        {
            System.out.println("The entered number is "+n+", it is a prime number");  
            System.out.println();
        }
        else
        {
            System.out.println("The entered number is "+n+", it is not prime number");
            System.out.println();
        }
        h=d=b=0;                        
        for(r=n-1;r>0;r--)                
        {                    
            h=0;
            for(d=1;d<r;d++)
            {
                if(r%d==0)
                {
                    h++; 
                }                    
            }
            if(h==1)
            {
                System.out.println("The nearest prime number less than the original number is "+r);
                b+=69;/*Remove the '69', & replace it with '1', if you want to customize
                       the number of prime numbers you get below the entered number*/                
            } 
            if(b==69)//And for that! remove the '69', & replace it with the required number of prime numbers you want
            {
                break;               
            } 
        } 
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
