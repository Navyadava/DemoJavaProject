package firstassignment;

public class Calculator 
{
	int a=30;
	int b=50;
	int c=a+b;
	int d=a-b;
	int e=a*b;
	int f=a%b;
	
	
	public void printdata()
	{
		System.out.println("Addition:"+c);
		System.out.println("Subtraction:"+d);
		System.out.println("Multiplication:"+e);
		System.out.println("Division:"+f);
	}
	
	public static void main(String[]args)
	{
		Calculator xyz=new Calculator();
		xyz.printdata();
		
	}

}
