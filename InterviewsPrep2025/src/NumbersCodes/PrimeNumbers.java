package NumbersCodes;
import java.util.Scanner;

public class PrimeNumbers 
{
	public static boolean isPrime(int number)
	{ // Renamed for better readability
		if (number < 2) 
		{
			return false; // Prime numbers are greater than 1
		}

		for (int i = 2; i <= number / 2; i++) 
		{
			if (number % i == 0)
			{
				return false; // If divisible, not prime
			}
		}
		return true; // If no divisor found, it's prime
	}

	public static void main(String args[]) 
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");

		int number = input.nextInt();
		input.close(); // Close scanner to prevent memory leaks

		if (isPrime(number)) 
		{
			System.out.println(number + " is a prime number.");
		} 
		else 
		{
			System.out.println(number + " is not a prime number.");
		}
	}
}
