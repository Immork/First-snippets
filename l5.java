import java.util.Scanner;

public class l5
{
    public static void main()
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter any number to reverse it :");
        int n=s.nextInt();
        int nd=n;
        
        
        //length of the number
        int l=0;
        while(nd!=0)
        {
            nd=(int)nd/10;
            l++;                       
        }
        
        
        //Storing the numbers
        int ln[]=new int[l];
        nd=n;
        
        for(int i=l-1;i>=0;i--)
        {
            ln[i]=nd%10;
            nd=nd/10;             
        }
        
        //Printing the numbers
        for(int i=l-1;i!=-1;i--)
        {
            System.out.print(ln[i]);                       
        }
        
       
        
    }
    
}
