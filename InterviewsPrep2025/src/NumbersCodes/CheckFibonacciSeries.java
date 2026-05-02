package NumbersCodes;
import java.util.Scanner;

public class CheckFibonacciSeries {	
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        
        int number = input.nextInt();  // Number of Fibonacci terms to print
        int num1 = 0, num2 = 1, num3;
        
        System.out.println("Fibonacci series up to " + number + " terms:");
        
        for (int i = 0; i < number; i++) {  // Loop runs 'number' times
            System.out.print(num1 + " ");
            num3 = num1 + num2;
            num1 = num2;
            num2 = num3;
        }
        
        input.close(); // Closing the scanner
    }
}


		


