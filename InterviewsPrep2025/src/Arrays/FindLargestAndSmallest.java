package Arrays;

public class FindLargestAndSmallest 
{
	public static void main(String args[])
	{
		int[] array = {5, 51, 53, 3, 38, 31, 82, 97, 51, 58};
		int min = array[0];
		int max = array[0];
		
		for (int num : array) 
		{
			if(num<min)
			{
				min = num;
			}
			
			if(num>max)
			{
				max = num;
			}
		}
		
		System.out.println("smallest element : " +min);
		System.out.println("Largest element : " +max);
	}
}
