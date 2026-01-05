package optionsclassdemo2;

import java.io.File;

public class ReadingFiles {

	public static void main(String[] args) {
		
		String location="/Users/mukeshotwani/Documents/ClassContent/";
		
		File src=new File(location);
		
		File[] arr=src.listFiles();
		
		for(File file:arr)
		{
			System.out.println(file.getName());
			
			if(file.getName().contains("SetExamples"))
			{
				boolean status=file.delete();
				
			}
		}
		

	}

}
