package NumbersCodes;
import java.util.HashSet;

public class RemoveDuplicateFromArray
{
	public static void main(String args[])
	{
		int[] numbers = {4, 2, 7, 4, 8, 2, 9, 7, 10};

		HashSet<Integer> UniqueSet = new HashSet<>();

		for(int number : numbers)
		{
			UniqueSet.add(number);
		}

		int result[] = new int[UniqueSet.size()];
		int i = 0;
		for(int number : UniqueSet)
		{
			result[i] = number;
			i++;
		}

		System.out.println("Array after removing duplicates : ");
		for(int number : result)
		{
			int elements=number;
			System.out.print(elements+ " ");
		}

	}	
}