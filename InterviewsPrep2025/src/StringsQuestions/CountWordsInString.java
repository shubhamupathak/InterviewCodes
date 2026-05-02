package StringsQuestions;
import java.util.Scanner;
public class CountWordsInString 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");

		String str = input.nextLine();

		CountWordsInString(str);
	}

	public static void CountWordsInString(String str)
	{
		String Words[] = str.split("\\s+");
		int count = 0;
		for(String word : Words)
		{
			count++;
		}

		System.out.println("Number of words in " +str+ " are : " +count);

	}
}
