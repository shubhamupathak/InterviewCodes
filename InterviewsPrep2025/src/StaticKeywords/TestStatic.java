package StaticKeywords;

class Employee
{
	int Eid;
	int ESalary;
	static String CEO;
	
	public void Show()
	{
		System.out.println(Eid+ ":" +ESalary+ ":" +CEO);
	}
	
}

public class TestStatic 
{
	public static void main(String args[])
	{
		Employee shubh = new Employee();
		shubh.Eid = 1;
		shubh.ESalary = 50000;
		Employee.CEO = "Mukesh";
		
		Employee chetan = new Employee();
		chetan.Eid = 2;
		chetan.ESalary = 35000;
		Employee.CEO = "Rupesh";
		
		Employee.CEO="Rupesh";
		
		shubh.Show();
		chetan.Show();
	}
}
