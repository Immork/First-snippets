import java.util.Scanner;
public class SimpleFactors
{
    public static void main()
    {
        long num,f,m;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to factorise :");
        num=sc.nextLong();
        System.out.println(" "); 
        while(num<=0)
        {
            System.out.println("Please enter a number greater than 0 :");
            num=sc.nextLong();
            System.out.println(" ");
        }
        f=1;
        m=1;
        while(f<=num+5)
        {
            if(num%f==0)
            {
                m=num/f;
                System.out.println(f+" - "+m);                                
            }
            f++;
            if(f==m)
            {
                break;
            }
        }
    }    
}
