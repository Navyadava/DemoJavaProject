package oopconcept;

public abstract class DemoAbstractClass 
{
	int x=100;    //variable
	
	public void username()
	{
		x=200;
		System.out.println("sm002");
		System.out.println(x);
	}
	
	public abstract void password();
	
	public static void main(String[] args)
	{
		//DemoAbstractClass ac = new DemoAbstractClass();
		//ac.username();
	}
	
}
