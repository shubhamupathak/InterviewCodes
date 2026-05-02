package InterviewAsked;
import java.util.HashSet;
import java.util.Scanner;

public class FirstRepeatedChar
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");
		
		String str = input.nextLine();
		char result = FindFirstRepeated(str);
		if(result!='1')
		{
			System.out.println("First repeated character from string is : \n" +result);
		}
		else
		{
			System.out.println("Character not found.");
		}
	}
	
	public static char FindFirstRepeated(String str)
	{
		HashSet<Character> Found = new HashSet<>();
		for(int i = 0; i < str.length(); i++)
		{
			char ch = str.charAt(i);
			if(Found.contains(ch))
			{
				return ch;
			}
			else
			{
				Found.add(ch);
			}
		}
		return '1';
	}
}
