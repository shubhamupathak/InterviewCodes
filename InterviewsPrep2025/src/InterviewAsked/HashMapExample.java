package InterviewAsked;

import java.util.HashMap;
import java.util.Scanner;

public class HashMapExample {
    public static void main(String[] args) 
    {
    	System.out.println("Enter a string ");
    	Scanner input = new Scanner(System.in);
    	
    	String str = input.nextLine();
    	
    	HashMap<Character, Integer> map = new HashMap<>();
    	
    	char[] array = str.toCharArray();
    	
    	for (char c : array) 
    	{
			if(map.containsKey(c))
			{
				map.put(c, map.get(c)+1);
			}
			else
			{
				map.put(c, 1);
			}
		}
    	
    	System.out.println(map);
    }
}
