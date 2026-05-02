package StringsQuestions;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class FindDuplicateCharInString 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string : ");

		String str = input.nextLine();
		char Array[] = str.toCharArray();
		HashMap<Character,Integer> Map = new HashMap<>();

		for(char ch : Array)
		{
			if(Map.containsKey(ch))
			{
				Map.put(ch, Map.get(ch)+1);
			}
			else
			{
				Map.put(ch, 1);
			}
		}

		Set<Character> Set = Map.keySet();
		System.out.println("Duplicate characters in string are : ");
		for(Character ch : Set)
		{
			if((Map.get(ch)>1))
			{
				System.out.print(ch+ ":" +Map.get(ch)+ " ");
			}
		}
	}
}
