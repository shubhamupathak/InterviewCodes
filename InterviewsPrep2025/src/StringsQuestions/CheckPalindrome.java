package StringsQuestions;
import java.util.Scanner;

public class CheckPalindrome 
{
	public static boolean IsStringPalindrome(String str)
	{
		int firstIndex = 0;
		int lastIndex = str.length()-1;
		
		while(firstIndex<lastIndex)
		{
			if(str.charAt(firstIndex)!= str.charAt(lastIndex))
			{
				return false;
			}
			firstIndex++;
			lastIndex--;
		}
		return true;
	}

	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");
		
		String str = input.nextLine();
		
		if(IsStringPalindrome(str))
		{
			System.out.println(str+ " is a palindrome string.");
		}
		else
		{
			System.out.println(str+ " is not a palindrome string.");
		}
	}
}
