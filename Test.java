import java.util.*;

public class Test{
    public static void main(String args[])
    {
        Unique4Digit ud = new Unique4Digit();
        int my[]=new int[4];
        ud.generateNumber();
        my =  ud.getNumber();
        System.out.println(my[0]+"|"+my[1]+"|"+my[2]+"|"+my[3]+"|\n");
    }
}
