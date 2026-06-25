import java.util.*;

public class Unique4Digit
{
    Random r=new Random();
    Scanner s=new Scanner(System.in);

    StringBuffer user =new StringBuffer();/*User given 4digit number*/
    int sys[]=new int[4];/*System generated 4digit number*/
    int g=0/*gussed number*/,ep=0/*exact position matched*/;

    public void generateNumber()
    {
        sys[0]=r.nextInt(1,10);
        for(int i=1;i<=3; )
        {
            int rep = 0; // flag variable
            int temp = r.nextInt(0,10);
            for(int j=0; j<i ; j++)
            {
                if( sys[j] == temp )
                {   rep = 1;
                    break;
                }    
            }
            if( rep == 0 )
            {    sys[i] = temp;
                i++;
            }
        }
    }

    public void printSYSNumber()
    {
        System.out.println(sys[0]+"|"+sys[1]+"|"+sys[2]+"|"+sys[3]+"|\n");
    }

    public int[] getNumber()
    {
        return sys;
    }

    public void get4Dnumber()
    {        
        int t=0;
        do
        {
            t=user.length();
            System.out.println("Enter a four digit number");
            user.insert(0,s.nextLine());    
        }
        while(user.length()-t!=4);
    }

    public void check4Dnumber()
    {
        g=0;ep=0;
        for(int i=0;i<=3;i++)
        {
            if(sys[i]==user.charAt(0)){g++;}
            if(sys[i]==user.charAt(1)){g++;}
            if(sys[i]==user.charAt(2)){g++;}
            if(sys[i]==user.charAt(3)){g++;}
        }
        for(int i=0;i<=3;i++)
        {
            if(sys[i]==user.charAt(i)){ep++;}
        }
    }

    public void doUntil()
    {
        Unique4Digit ud = new Unique4Digit();
        do
        {
            ud.get4Dnumber();
            ud.check4Dnumber();
            System.out.println
            ("        "+"Number matched:"+g+"Position matched:"+ep);
            System.out.println();
        }
        while(g!=4 && ep!=4);
    }
    public static void main()
    {
        Unique4Digit ud = new Unique4Digit();
        ud.generateNumber();
        ud.doUntil();
        
        /*
        for(int xx=0;xx<=200;xx++)
        {
        ud.generateNumber();            
        }
         */
    } 
}
