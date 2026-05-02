package Serialization;

import java.io.*;

public class DeserializableExample
{
	public static void main(String args[]) throws Exception
	{
		FileInputStream fInput = new FileInputStream("C:\\MyFiles\\Interviews\\InterviewsPrep2025\\files\\serialization.txt");
		ObjectInputStream ObjIn = new ObjectInputStream(fInput);
		
		student stud2 = (student) ObjIn.readObject();
		ObjIn.close();
		fInput.close();
		
		System.out.println("ID : " +stud2.id+ " name : " +stud2.name);
		System.out.println("Addition of two numbers are : " +stud2.addition());
		System.out.println("Deserialize success.");
	}
}
