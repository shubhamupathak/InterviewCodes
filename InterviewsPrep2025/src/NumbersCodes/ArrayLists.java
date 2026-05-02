package NumbersCodes;
import java.util.ArrayList;

public class ArrayLists 
{
	public static void main(String args[])
	{
		ArrayList<Integer> a = new ArrayList<Integer>();
		
		a.add(1);
		System.out.println(a);
		
		a.add(0, 2);
		System.out.println(a);
		
		for(int number : a)
		{
			System.out.println(number);
		}
	}
	


	
}


