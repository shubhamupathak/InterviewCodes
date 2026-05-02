package NumbersCodes;
import java.util.Scanner;

public class SumofDigitsofNumbers 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a number : ");

		long number = input.nextLong();
		long sum = 0;
		while(number!=0)
		{
			long digits = number % 10;
			sum = sum + digits;
			number = number / 10;
		}

		System.out.println("SUm of digits : " + sum);
	}
}
