package firstpkg;

import java.io.File;
import java.io.FileReader;


public class FileHandling 
{
	public static void readtextdata() throws Exception
	{
		//File f = new File("c:\\TestData\\data.txt");
		File f = new File("./textdata/abc.txt");
		
		FileReader fr = new FileReader(f); 
		
		int r = fr.read();
		
		System.out.println(fr.read());
		
	}
	public static void main(String[] args) throws Exception
	{
		readtextdata();
	}

}
