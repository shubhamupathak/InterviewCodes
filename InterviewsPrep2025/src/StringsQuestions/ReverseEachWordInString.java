package StringsQuestions;

import java.util.Scanner;

public class ReverseEachWordInString 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");
		
		String str = input.nextLine();
		String origstr = str;
		String Words[] = str.split("\\s+");
		String Reversed = "";
		for(int i = 0; i < Words.length; i++)
		{
			String word = Words[i];
			char ch;
			String empstr = "";
			for(int j = 0; j<word.length(); j++)
			{
				ch = word.charAt(j);
				empstr = ch+empstr;
			}
			Reversed = Reversed+empstr+" ";
		}
		
		System.out.println("Original string : " +origstr);
		System.out.println("Reversed string : " +Reversed);
	}
}
