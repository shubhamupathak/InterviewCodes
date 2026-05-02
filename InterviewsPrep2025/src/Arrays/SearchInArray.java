package Arrays;
import java.util.Scanner;
public class SearchInArray 
{
	public static void main(String args[])
	{
		int[] array = {5, 2, 9, 1, 6, 3}; 
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a element to search for : ");
		int element = input.nextInt();
		
		int index = 0;
		for(int ele : array)
		{
			if(element==ele)
			{
				System.out.println("Element found at index : " +index);
				break;
			}
			index++;
		}
	}
}
