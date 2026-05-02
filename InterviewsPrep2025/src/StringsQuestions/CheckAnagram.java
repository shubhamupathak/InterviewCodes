package StringsQuestions;

public class CheckAnagram
{
	public static void main(String args[])
	{
		String str1 = "Listen";
		String str2 = "Absent";
		
		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();
		
		char charArray1[] = str1.toCharArray();
		char charArray2[] = str2.toCharArray();
		
		sortArrays(charArray1);
		sortArrays(charArray2);
		
		if(IsAnagram(charArray1,charArray2))
		{
			System.out.println("Anagram");
		}
		else
		{
			System.out.println("Not Anagram");
		}
	}


	public static void sortArrays(char Array[])
	{
		char temp;
		for(int i=0; i<Array.length-1;i++)
		{
			for(int j = 0; j < Array.length-1-i;j++)
			{
				if(Array[j]>Array[j+1])
				{
					temp = Array[j];
					Array[j] = Array[j+1];
					Array[j+1] = temp;
				}
				
			}
		}	
	}
	public static boolean IsAnagram(char Array1[], char Array2[])
	{
		if(Array1.length==Array2.length)
		{
			for(int i =0; i < Array1.length; i++)
			{
				if(Array1[i]!=Array2[i])
				{
					return false;
				}
			}
			return true;
		}
		return false;
	}
}
