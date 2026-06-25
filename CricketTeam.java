import java.util.*;

public class CricketTeam
{
    public static void main()
    {
        // find the max of 30000 numbers.
        System.out.println("The maximum strength of the cricket team is 15");
        System.out.println("Please enter your respictive roll numbers:");
        Scanner s=new Scanner(System.in);
        int a[]=new int[14];
        int p=1;
        int c=0;
        for(int i=0;i<=15;i++)
        {
            if(p<=14)
            {
                System.out.print(p+".");
                a[i]=s.nextInt();                
                p++;
            } 
        }
        System.out.println("Thank you for your support!!");
        int i=13;
        p=14;
        while(p>=1)
        {
            System.out.print(p+".");
            System.out.print(a[i]);
            System.out.println("  ");
            p--;
            i--;
        }
    }
}
