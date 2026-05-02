package Interfaces;

public class MyTestInterace implements TestInter
{
	@Override
	public void display() 
	{
		System.out.println("Hello");
		
	}
	
	public static void main(String args[])
	{
		MyTestInterace In = new MyTestInterace();
		In.display();		
	}

}
