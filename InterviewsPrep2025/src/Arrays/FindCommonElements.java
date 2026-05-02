package Arrays;
import java.util.HashSet;
public class FindCommonElements 
{
	public static void main(String args[])
	{
		int[] array1 = {1, 2, 3, 4, 5, 6};
        int[] array2 = {4, 5, 6, 7, 8, 9};
        
        HashSet<Integer> Elements = new HashSet<>();
        
        for (Integer element : array1) 
        {
			Elements.add(element);
		}
        System.out.println("Common Elements are : ");
        for (Integer element2 : array2) 
        {
        	if(Elements.contains(element2))
        	{
        		System.out.print(element2+ " ");
        	}
		}
        
	}
}
