package StringsQuestions;
import java.util.Scanner;


public class PrintEvenIndexChar 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");
		
		String str = input.nextLine();
		char strtocharArray[] = str.toCharArray();
		
		for(int i =0; i<strtocharArray.length;i++)
		{
			if(i%2==0)
			{
				System.out.print(strtocharArray[i]+ " ");
			}
		} 	
	}
}
