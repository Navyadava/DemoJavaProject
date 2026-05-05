package firstpkg;

public class Calculations 
{
	//Global Variable
	static int a=20;
	int b=30;
	
	int c=a+b;

	public int sum() //this is called method declaration 
	{ // this is called method body //(method has two parts*method declaration and body)
		//Local Variable
		int a=40;
		int b=60;            //methods are two types 1. no arguement 
		
		int c=a+b;
		
		System.out.println(c);
		
		System.out.println(a);
		System.out.println(b);
		//System.out.println(a+b);    //50
		//System.out.println(a+40);   //60
		return a;
		
		//System.out.println("a" + b); //a30 //conc
		//System.out.println("Sum of a & b: "+c);
		
	
	}
	
	public void addition(int a, int b)     // 2. method with argument
	{
		int c = a+b;
		System.out.println("addition of 2 numbers: "+c);
	}
	
	public void subtraction()
	{
		int c=a-b;
		System.out.println("subtraction between a & b: "+c);
		
	}

	public static void main(String[]args)
	{
		Calculations cal=new Calculations();
		 int x= cal.sum();
		 System.out.println(a);
		cal.subtraction();
		cal.addition(30, 40);
		
	}
	

}
