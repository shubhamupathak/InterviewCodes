package StringsQuestions;
import java.util.Scanner;

public class StringPermutations 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");

		String str = input.nextLine();

		CheckPermutations(str, "");
	}

	public static void CheckPermutations(String str, String Permutation)
	{
		if(str.isEmpty())
		{
			System.out.println(Permutation);
		}

		for(int i =0; i < str.length();i++)
		{
			char ch = str.charAt(i);
			String remaining = str.substring(0,i)+str.substring(i+1);
			CheckPermutations(remaining,Permutation+ch);
		}
	}
}
