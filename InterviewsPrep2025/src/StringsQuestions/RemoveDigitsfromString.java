package StringsQuestions;

import java.util.Scanner;

public class RemoveDigitsfromString 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : " );
		
		String str = input.nextLine();
		
		String origstr = str;
		
		String repstr = str.replaceAll("\\d", "");
		
		System.out.println("Original string is : " +origstr);
		System.out.println("Replaced string is : " +repstr);
	}
}
