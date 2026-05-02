package Arrays;

public class AddOnlyIntegers 
{
	public static void main(String args[])
	{
		AddOnlyIntegers Add = new AddOnlyIntegers();
		Add.AddFromCharArray();
		Add.AddFromStringArray();
	}
		public void AddFromCharArray()
		{
			char[] array = {'a','5', '9', '6', '3', 'a','-'};
	        int sum = 0;
	        for(char ch : array)
	        {
	            if(Character.isDigit(ch))
	            {
	                sum = sum + Character.getNumericValue(ch);
	            }
	        }
	        
	        System.out.println("Sum of numeric values of char array : " +sum);
		}
		
		public void AddFromStringArray()
		{
			String[] array = {"a","5", "9", "6", "3", "a","-"};
			int sum=0;
			for(String element : array)
			{
				if(element.matches("\\d"))
				{
					int num = Integer.parseInt(element);
					sum = sum + num;
				}
			}
			System.out.println("Sum of numeric values of string array : " +sum);
		}
}
