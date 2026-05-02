package NumbersCodes;
import java.util.Scanner;

public class FactorialOfGivenNumber 
{
    public static void main(String args[]) 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        
        input.close(); // Closing scanner to prevent memory leak
        long factorial = 1; // Use long to handle large values
        
        // Factorial calculation using loop
        for (int i = 1; i <= number; i++)
        {
            factorial *= i;
        }
        System.out.println("Factorial of " + number + " is: " + factorial);
    }
}

