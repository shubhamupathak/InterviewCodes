package Arrays;

public class FindMissing
{
	public static void main(String args[])
	{
		int[] array = {1, 2, 4, 6, 7, 9, 10};
		int start = array[0];
		int end = array[array.length-1];
		
		boolean[] IsPresent = new boolean[end+1];
		
		for (int num : array) 
		{
			IsPresent[num] = true;
		}
		
		for(int i = start; i <= end; i++)
		{
			if(!IsPresent[i])
			{
				System.out.print(i+ " ");
			}
		}
	}
}
