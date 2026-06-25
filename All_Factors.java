import java.util.Scanner;
public class All_Factors
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        long num;
        int a=-1,t=1;
        int f[]=new int [1000];
        do
        {
            System.out.println("Enter a number to factorise :");
            num=sc.nextLong();
            System.out.println();
        }
        while(num<=0);      

        while(num!=1)
        {
            for(int i=2;i<=num;i++)
            {
                if(num%i==0)
                {
                    a++;
                    f[a]=i;
                    num/=i;
                    break;
                }
            }
        }
        
        for(int i=0;i<=a;i++,t++)
        {
            System.out.print(f[i]);
            if(t%12==0){System.out.println();}
            if(i!=a){System.out.print(" × ");}

        }
        t=0;
        System.out.println();
        System.out.println();
        for(int tp1=0;tp1<=a;tp1++)
        {
            if(f[tp1]!=0)
            {
                if(tp1!=0){System.out.print(" × ");}
                System.out.print(f[tp1]+"^");
                for(int tp2=a;tp2>=0;tp2--)
                {
                    if(f[tp1]==f[tp2])
                    {
                        t++;
                        f[tp2]=0;
                    }
                    if(f[tp1]==0){break;}
                }
                System.out.print(t);                
            }
            t=0;
        }

    }
}
