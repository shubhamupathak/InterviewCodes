package NumbersCodes;

import java.util.HashSet;

public class PrintDuplicateElementsfromArray 
{
	public static void main(String args[])
	{
		int[] numbers = {4, 2, 7, 4, 8, 2, 9, 7, 10};

		HashSet<Integer> UniqueSet = new HashSet<>();
		HashSet<Integer> Duplicate = new HashSet<>();

		for(int number : numbers)
		{
			if(!UniqueSet.add(number))
			{
				Duplicate.add(number);
			}
		}

		System.out.println("Unique elements from array : " +UniqueSet);
		System.out.println("Duplicates elements from array :" +Duplicate);
	}
}
