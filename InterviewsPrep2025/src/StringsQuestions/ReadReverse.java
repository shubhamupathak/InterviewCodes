package StringsQuestions;

public class ReadReverse 
{
	public static void main(String[] args) 
	{
		String str = "Java Is programming langauage";
		String[] words = str.split("\\s+");//split by space / " "
		//words = {"Java","Is","programming","langauage"}

		String reversed = "";
		for (int i = words.length - 1; i >= 0; i--) 
		{
			reversed = reversed+words[i];
			if (i != 0) 
			{
				reversed = reversed+" ";
			}
		}

		System.out.println(reversed);
	}
}
