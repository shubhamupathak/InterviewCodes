package StarPattern;

public class StarLeftTraingle 
{
	// Function to demonstrate printing pattern
		public static void StarLeftTri(int n)
		{
			int r, c;
			for(r=1; r<=n;r++)
			{
				// nested 2nd loop
				for (c = 2 * (n - r); c >= 0; c--) 
				{
					// printing spaces
					System.out.print(" ");
				}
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
			StarLeftTri(k);
		}

}
