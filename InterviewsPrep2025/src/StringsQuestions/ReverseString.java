package StringsQuestions;

import java.util.Scanner;

public class ReverseString 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");
		
		String str = input.nextLine();
		String origstr = str;
		int length = str.length()-1;
		String reverse = "";
		for(int i=length; i>=0; i--)
		{
			reverse = reverse + str.charAt(i);
		}
		
		System.out.println("Orignal string : " +origstr);
		System.out.println("Reverse string : " +reverse);
	}
}
