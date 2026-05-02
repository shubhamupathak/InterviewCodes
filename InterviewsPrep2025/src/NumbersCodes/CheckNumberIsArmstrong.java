package NumbersCodes;
import java.util.Scanner;

public class CheckNumberIsArmstrong 
{
	public static boolean IsArmstrong(int number) 
	{ // Renamed function
		int originalNumber = number;
		int digitsInNumber = String.valueOf(number).length();
		int result = 0;

		while (number != 0) 
		{
			int remainder = number % 10; // Extract last digit
			result += Math.pow(remainder, digitsInNumber); // Raise it to the power of digits count
			number = number / 10; // Remove last digit
		}

		return originalNumber == result; // Check if it's Armstrong
	}

	public static void main(String args[]) 
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");

		int number = input.nextInt();
		input.close(); // Closing scanner

		if (IsArmstrong(number)) 
		{
			System.out.println(number + " is an Armstrong number.");
		} else 
		{
			System.out.println(number + " is not an Armstrong number.");
		}
	}
}
