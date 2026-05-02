package StringsQuestions;


public class ArraySortIntegers 
{
	public static void main(String args[])
	{
		int[] array = {7,3,9,4,22};
		int temp = 0;
		for(int i = 0; i<array.length; i++)
		{
			for(int j = i+1; j<array.length; j++)
			{
				if(array[i]>array[j])
				{
					temp = array[i];
					array[i] = array[j];
					array[j] = temp;
				}
			}
		}

		System.out.println("Sorted array is : ");
		for(int elements : array)
		{
			System.out.print(elements+ " ");
		}
	}
}
