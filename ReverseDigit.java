import java.util.Scanner;
public class ReverseDigit
{
    public static void main()
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter any number to reverse it :");
        long n=s.nextLong();
        long nd=n;        
        //length of the number
        long l=0;
        while(nd!=0)
        {
            nd=nd/10;
            l++;                       
        }    
        //Storing the numbers
        long ln[]=new long[(int)l];
        nd=n;
        for(long i=l-1;i!=-1;i--)
        {
            ln[(int)i]=nd%10;
            nd=nd/10;  

        }       
        //Printing the numbers
        for(long i=l-1;i!=-1;i--)
        {
            System.out.print(ln[(int)i]);
        }              
    }
}
