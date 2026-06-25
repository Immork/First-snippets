import java.util.Scanner;

public class Encrypt_It
{
    public static void main()
    {
        Scanner s=new Scanner(System.in);

        System.out.print("Enter the text to encrypt-");
        String text=s.nextLine();
        System.out.println();

        char ctext[]=text.toCharArray();
        char etext[]=new char[ctext.length];
        for(int i=0,count=1;i<=ctext.length-1;i++,count++)
        {

            if(count%2==0)
            {
                etext[i]=(char)(ctext[i]+count);
                if((ctext[i]+count)>128)
                {
                    etext[i]=ctext[i];                        
                }
            }
            else
            {   
                etext[i]=(char)(ctext[i]-count);
                if((char)(ctext[i]-count)<0)
                {
                    etext[i]=ctext[i];                        
                }
            }

        }
        //PRINT IT
        for(int i=0;i<=ctext.length-1;i++)
        {
            System.out.println(ctext[i]+"  "+etext[i]);
        }
        System.out.println("Text for copying");
        for(int i=0;i<=ctext.length-1;i++)
        {
            System.out.print(etext[i]);
        }
    }
} 
