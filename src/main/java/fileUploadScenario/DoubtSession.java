package fileUploadScenario;

import java.io.File;

public class DoubtSession
{

	public static void main(String[] args) 
	{
			
		File src=new File(System.getProperty("user.dir")+"/Sample1.txt");
		
		System.out.println(src.exists());

	}

}
