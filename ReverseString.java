import java.util.Scanner;

public class ReverseString {
    public static void main() {        
        Scanner scanner = new Scanner(System.in);        
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();        
        String reversed = reverseString(input);        
        System.out.println("Reversed string: " + reversed);       
        scanner.close();
    }    

    public static String reverseString(String str) {
        StringBuilder reversed = new StringBuilder(str);
        return reversed.reverse().toString();
    }
}
