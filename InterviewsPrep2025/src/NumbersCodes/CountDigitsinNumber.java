package NumbersCodes;
import java.util.Scanner;
public class CountDigitsinNumber 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a number : ");

		long number = input.nextLong();
		long orignumber = number;
		int count=0;
		if(number==0)
		{
			number = 1;
		}
		else if(number<0)
		{
			number = number * -1;
		}

		while(number!=0)
		{
			number = number/10;
			count++;
		}

		System.out.println("number of digits in given number - " +orignumber+ " : " +count);
	}
}
