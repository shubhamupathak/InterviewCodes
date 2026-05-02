package StringsQuestions;
import java.util.Scanner;

public class CountVowelsConsonents 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");

		String str = input.nextLine();
		str = str.toLowerCase();
		char[] strArray = str.toCharArray();
		int vowels =0, consonents=0;
		for(char ch : strArray)
		{
			if(ch>='a' && ch<='z')
			{
				if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
				{
					vowels++;
				}
				else
				{
					consonents++;
				}
			}

		}

		System.out.println("Count of vowels in given string is : " +vowels);
		System.out.println("Count of the consonents in given string are : " +consonents);
	}	
}
