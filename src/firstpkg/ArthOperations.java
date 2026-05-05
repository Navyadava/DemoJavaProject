package firstpkg;

public class ArthOperations
{
	/*
	public ArthOperations()
	{
		int a=40;
		int b=60;            
		int c=a+b;
		System.out.println("this is sum using constructor: "+c);
		
	}
	*/	
		
	//public ArthOperations
	
	public int sum()
	{
		int a=40;
		int b=60;            
		int c=a+b;
		return c;
		
		
		
	
	}
	
	public void addition(int a, int b)     
	{
		int c = a+b;
		System.out.println("addition of 2 numbers: "+c);
	}
	
	public static void main(String[]args)
	{
		ArthOperations cal = new ArthOperations();
		
		
	}
	

}
