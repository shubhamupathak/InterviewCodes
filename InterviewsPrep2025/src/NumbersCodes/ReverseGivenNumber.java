package NumbersCodes;
import java.util.Scanner;

public class ReverseGivenNumber
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a number : ");
		
		int number = input.nextInt();
		int reversed = 0;
		
		while(number!=0)
		{
			int digits = number % 10;
			reversed = reversed * 10 + digits;
			number = number / 10;
		}
		
		System.out.println("reversed number is : " +reversed);
	}
}