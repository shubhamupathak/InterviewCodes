package NumbersCodes;
import java.util.Scanner;

public class CheckOddEven 
{
	public static boolean IsEven(int number) 
	{ // Renamed function for clarity
		return number % 2 == 0; // Directly return true or false
	}

	public static void main(String args[]) 
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");

		int number = input.nextInt();
		input.close(); // Closing scanner

		if (IsEven(number)) 
		{
			System.out.println(number + " is an even number.");
		} 
		else 
		{
			System.out.println(number + " is an odd number.");
		}
	}
}

