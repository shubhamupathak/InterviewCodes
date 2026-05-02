package StarPattern;
import java.io.*;

// Java code to demonstrate right star triangle
public class StarRightTriangle 
{
	// Function to demonstrate printing pattern
	public static void StarRightTri(int n)
	{
		int r, c;
		for(r=1; r<=n;r++)
		{
			for(c=1;c<=r;c++)
			{
				System.out.print("* ");
			}

			System.out.println();
		}
	}

	// Driver Function
	public static void main(String args[])
	{
		int k = 5;
		StarRightTri(k);
	}
}
