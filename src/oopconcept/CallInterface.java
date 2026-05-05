package oopconcept;

public class CallInterface implements DemoInterface 
{
	
	
	public void meth1() 
	{
		System.out.println("this is method1");
		
	}


	public void meth2() 
	{
		System.out.println("this is method2");
		
	}
	
	public static void main(String[] args)
	{
		CallInterface ci = new CallInterface();
		ci.meth1();
		ci.meth2();
	}

}
