package NumbersCodes;

import java.util.Scanner;

public class SwapWithoutThirdVariable 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a first number : ");

		long number1 = input.nextLong();
		System.out.println("Enter a second number : ");
		long number2 = input.nextLong();

		number1 = number1+number2;
		number2 = number1-number2;
		number1 = number1-number2;

		System.out.println("number1 is : " +number1+ " and number2 is : " +number2);
	}
}
