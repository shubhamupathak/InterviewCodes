package NumbersCodes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class OddEvenInRange 
{

	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a starting number : ");
		int start = input.nextInt();
		
		System.out.println("Enter a ending number : ");
		int end = input.nextInt();
		
		System.out.println("even numbers between " +start+ " and " +end+ " are :");
		for(int i = start; i <=end;i++)
		{
			if(i%2==0)
			{
				System.out.print(i+ ",");
			}
		}
		
		System.out.println(" \nodd numbers between " +start+ " and " +end+ " are :");
		for(int i = start; i <=end;i++)
		{
			if(i%2!=0)
			{
				System.out.print(i+ ",");
			}
		}
	}

	
}
