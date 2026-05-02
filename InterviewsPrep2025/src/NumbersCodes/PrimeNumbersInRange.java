package NumbersCodes;
import java.util.Scanner;

public class PrimeNumbersInRange 
{
	public static boolean IsPrime(int number)
	{
		for(int i=2;i<=number/2;i++)
		{
			if(number%i==0)
			{
				return false;
			}
		}
		return true;
	}
	
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a start number :");
		int start = input.nextInt();
		
		System.out.println("Enter a end number :");
		int end = input.nextInt();
		
		System.out.println("Prime number in given range are :");
		for(int i = start; i<=end; i++)
		{
			if(IsPrime(i))
			{
				System.out.print(i+ " ");
			}
		}
	}

}
