package Arrays;

public class SortCharArray 
{
	public static void main(String args[])
	{
		char[] charArray = {'A', 'X', 'M', 'T', 'P', 'G', 'J', 'L', 'E', 'Z'};
		char temp;
		for(int i = 0 ; i < charArray.length; i++)
		{
			for(int j = i+1; j < charArray.length; j++)
			{
				if(charArray[i]>charArray[j])
				{
					temp = charArray[i];
					charArray[i] = charArray[j];
					charArray[j] = temp;
				}
			}
		}
		for (char c : charArray) 
		{
			System.out.print(c+ " ");
		}
	}
}
