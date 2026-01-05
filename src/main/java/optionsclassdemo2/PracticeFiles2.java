package optionsclassdemo2;

import java.io.File;

public class PracticeFiles2 {

	public static void main(String[] args) {
	
		String path= "D:/Automation Class";
		

		File file= new File(path);
		File [] list =file.listFiles();
		
		for (File s:list) {
			String name=s.getName();
			System.out.println(name);
		}
		
		
		
	}

}
