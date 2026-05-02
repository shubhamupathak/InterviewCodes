package Arrays;

public class SortIntArray 
{
	public static void main(String args[])
	{
		int[] array = {23, 78, 45, 12, 89, 67, 34, 90, 56, 11};
		int temp;
		for(int i = 0; i < array.length; i++)
		{
			for(int j = i+1; j < array.length; j++)
			{
				if(array[i]>array[j])
				{
					temp = array[i];
					array[i] = array[j];
					array[j] = temp;
				}
			}
		}
		for (int i : array) 
		{
			System.out.print(i+ " ");
		}
	}
}
