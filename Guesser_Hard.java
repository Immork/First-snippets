import java.util.Scanner;
import java.util.Random;
public class Guesser_Hard
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Random r=new Random();
        int i,s;
        System.out.println("Welcome to number guesser! Guess the number correctly between 0-100 to win the game!");
        System.out.println(" ");
        System.out.println(" ");
        do
        {
            s=r.nextInt(0,99);
            System.out.println("Enter your Guess:");
            i=sc.nextInt();
            System.out.println(" ");
            if(i>s)
            {
                System.out.println("Your guess is greater than the number");
            }
            if(i<s)
            {
                System.out.println("Your guess is less than the number");
            }         
        }
        while(i!=s);
        System.out.println("Winner!!!");

      
    }
}
