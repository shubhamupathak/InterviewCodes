package Serialization;

import java.io.*;

public class SerializeExample
{
	public static void main(String args[]) throws Exception
	{
		student stud = new student();
		stud.studentdetails(1, "Shubham");
		stud.addition();
		FileOutputStream output = new FileOutputStream("C:\\MyFiles\\Interviews\\InterviewsPrep2025\\files\\serialization.txt");
		ObjectOutputStream objout = new ObjectOutputStream(output);
		
		objout.writeObject(stud);
		objout.close();
		output.close();
		
		System.out.print("Serialization done Success.");
	}
}