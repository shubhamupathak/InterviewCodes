package Serialization;

import java.io.*;

class student implements Serializable
{
	int id;
	String name;
	
	public void studentdetails(int id, String name)
	{
		this.id=id;
		this.name=name;
	}
	
	public int addition()
	{
		int a = 5, b = 10;
		int c = 0;
		return c = a + b;
	}
}
