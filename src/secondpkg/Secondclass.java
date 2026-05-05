package secondpkg;

import firstpkg.FirstClass;

class Secondclass 
{

	public static void main(String[] args) 
	{
		int a=100;
		System.out.println(a);
		
		System.out.println("this ia java class for automation");
		
		String automation = "Selenium";
		
		System.out.println(automation);
		
		//FirstClass xyz=new FirstClass();
		//xyz.printdata();
		
		
		System.out.println(FirstClass.d);
		FirstClass.printdata();
	} 

}
