package firstassignment;

public class Studentassignment
{
	String name = "Sweety";
	int regno = 20;
	
	public void printdata()
	{
		System.out.println("Student name:" + name);
		System.out.println("registration number:" + regno);
		
	}
	
	public static void main(String[]args) 
	{
		Studentassignment details = new Studentassignment();
		details.printdata();
		
	}

}
