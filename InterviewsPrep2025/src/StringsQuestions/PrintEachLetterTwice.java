package StringsQuestions;
import java.util.Scanner;
public class PrintEachLetterTwice 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");
		
		String str = input.nextLine();
		char[] strtoArray = str.toCharArray();
		for (char ch : strtoArray) 
		{
			System.out.print(ch+ "" +ch);
		}
	}
}
