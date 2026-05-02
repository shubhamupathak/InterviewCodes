package NumbersCodes;
import java.util.Scanner;

public class PalindromeNumber 
{
	public static boolean isPalindrome(int number) 
	{ // Renamed function for better clarity
		int originalNumber = number;
		int reverse = 0;

		while (number != 0) 
		{
			int digit = number % 10; // Extract last digit
			reverse = reverse * 10 + digit; // Append digit to reversed number
			number = number / 10; // Remove last digit
		}

		return originalNumber == reverse; // Check if palindrome
	}

	public static void main(String args[]) 
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");

		int number = input.nextInt();
		input.close(); // Closing scanner to prevent memory leaks

		if (isPalindrome(number))
		{
			System.out.println(number + " is a palindrome.");
		} 
		else 
		{
			System.out.println(number + " is not a palindrome.");
		}
	}
}

