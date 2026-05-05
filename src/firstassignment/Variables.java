package firstassignment;

public class Variables
{
	
	int a = 10;
	float b = 6.5f;
	char c = 'x';
	boolean d = true;
	String e = "Dog";
	
	public void printdata()
	{
		System.out.println("Integer:"+ a);
		System.out.println("Float:"+b);
		System.out.println("Char:"+c);
		System.out.println("Boolean:"+d);
		System.out.println("String:"+e);
		
	}
	
	public static void main(String[]args)
	{
		Variables abc = new Variables();
		abc.printdata();
				
		
	}

}
