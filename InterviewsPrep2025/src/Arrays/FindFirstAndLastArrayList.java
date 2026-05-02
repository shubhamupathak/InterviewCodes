package Arrays;
import java.util.ArrayList;
public class FindFirstAndLastArrayList 
{
	public static void main(String args[])
	{
		ArrayList<String> List1 = new ArrayList<>();
		List1.add("Shubham");
		List1.add("Nutan");
		List1.add("Hemant");
		
		System.out.println("First Element : " +List1.get(0));
		System.out.println("Last Element : " +List1.get((List1.size()-1)));
	}
}
