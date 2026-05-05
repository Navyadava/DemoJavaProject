package oopconcept;

public class CallAbsClass extends DemoAbstractClass
{

	
	public void password() {
		System.out.println("pass1234");
		
	}
	
	public static void main(String[] args)
	{
		CallAbsClass cac = new CallAbsClass();
		
		cac.username();
		cac.password();
	}
}
