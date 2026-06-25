import java.util.Scanner;
public class SimliestForm
{
    public static void main()
     {
         Scanner s=new Scanner(System.in);
         System.out.println("Enter the first number -");
         float Enter_the_first_number=s.nextFloat();
         System.out.println("Enter the second number -");
         float Enter_the_second_number=s.nextFloat();
         float fn,sn,fN,sN;         
         fN=Enter_the_first_number;
         sN=Enter_the_second_number;
         fn=fN;
         sn=sN;
         System.out.println("The simplified result -");
         while(sN!=0)
             {
                 if(fN>sN)
                     {
                         fN=fN-sN;                        
                     }
                 else
                     {
                         sN=sN-fN;
                     }
                 System.out.println(+fn+" : "+sn);
             }
             {
                 fn=fn/fN;
                 sn=sn/fN;
             }
         System.out.println(+fn+" : "+sn);
     }
    
}
