import java.util.Scanner;

public class CopyOfTable
{
    public static void main(String args[])
    {
        for(int i=1;i<=10;i++)
        {
            System.out.println(i+", ");
            for(int j=20;j<=30;j++)
            {
                System.out.println(j+", ");
                if(j==28)break;
            }
        }
        
        
    }
}
