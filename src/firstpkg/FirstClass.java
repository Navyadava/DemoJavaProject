package firstpkg;

public class FirstClass 
{
	int a=10;
	static float b=10.5f;
    static char c='x';
	public static String d="java";
	static boolean e=true;
	
	static String automation="Selenium";
	
	public static void printdata()
	{
		int a=20;
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
	}
	 public void auto()
	{
		System.out.println("this is java class for automation");
		
	}
	public static void main(String[]args)
	{
		FirstClass abc = new FirstClass();
		FirstClass.printdata();
		abc.auto();
		
		System.out.println(FirstClass.automation);
		//SecondClass sc = new SecondClass();
		//sc.main(args);
	
	}
	
}
