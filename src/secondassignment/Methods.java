package secondassignment;


public class Methods 
{
	//Global Variable
	int a=20;
	int b=30;
	
	int c=a+b;

	public int sum()
	{
		//Local Variable
		int a=40;
		int b=60;
		
		int c=a+b;
		
		System.out.println(c);
		
		System.out.println(a);
		System.out.println(b);
		return c;
	}
	
	public void subtraction()
	{
		int c=a-b;
		System.out.println("subtraction between a & b: "+c);
		
	}

	public static void main(String[]args)
	{
		Methods cal=new Methods();
		cal.subtraction();
		int x=cal.sum();
		cal.sum();
				
	}
	

}
