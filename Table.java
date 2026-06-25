import java.util.Scanner;
public class Table
{
    public static void main()
    {
        long m,num,n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number whose multiplication table you want");
        n=sc.nextLong();
        System.out.println("Enter upto which number you want");
        long upto=sc.nextInt();
        System.out.println(" ");
        System.out.println("The table of "+n+" upto "+upto+" -");
        for(m=1;m<=upto;m++)
        {
            System.out.println(+n+" × "+m+" = "+(n*m));
        }
    }    
}
