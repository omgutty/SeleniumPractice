package optionsclassdemo2;

import java.io.File;

import helper.Utility;


public class AssignmentReadfileandsort {

	public static void main(String[] args) throws InterruptedException {
		
		
		String Mainfolderpath= "D:/Functional Test case";
		
		File main= new File(Mainfolderpath);
		
		//getting the list and stroting in array
		File []list= main.listFiles();
		
		for (File file:list) {
			
			String filename=file.getName().trim();
			System.out.println(filename);
			
			// for dot operator split, in java we need to use back slash two times :-) by google
			String [] aftersplit=filename.split("\\.");
			int i=aftersplit.length;
			//System.out.println(i);// i got 2 as length
			//i need to pic after . so taking 1, before . is 0
			
			String aftrim=aftersplit[1].trim();
			System.out.println(aftrim);// we can ignore this step as well.
			
			if (aftrim.equalsIgnoreCase("pdf")) {
				
				// folder should available in system in this location.
				String pdffolder= "D:/temp/pdf";
				//creating the object of file
				File pdfdire= new File(pdffolder);
				Thread.sleep(5000);
				//creating another object , with two arguments, 
				//one parent directory, 
				//two name of the file we want to keep it inside 
				File destFile = new File(pdfdire, file.getName());
				
				//Utility for comparision
				//Utility.filepresent(destFile);
				// moving the file to destfile location which returns boolean 
				boolean success = file.renameTo(destFile);
				if (success) {
			        System.out.println("File moved to " + destFile.getAbsolutePath());
			    } else {
			        System.out.println("Failed to move the file: " + file.getName());
			    }
				
			}else if (aftrim.equalsIgnoreCase("png")) {
				String pngfolder= "D:/temp/png";
				Thread.sleep(5000);
				File pngdire= new File(pngfolder);
				Thread.sleep(5000);
				File destFile = new File(pngdire, file.getName());
				
				boolean success = file.renameTo(destFile);
				if (success) {
			        System.out.println("File moved to " + destFile.getAbsolutePath());
			    } else {
			        System.out.println("Failed to move the file: " + file.getName());
			    }
			}
			else if(aftrim.equalsIgnoreCase("mp4")) {
				Thread.sleep(5000);
				String mp4folder= "D:/temp/mp4";
			
				Thread.sleep(20000);
				File mp4dire= new File(mp4folder);
				Thread.sleep(20000);
				File destFile = new File(mp4dire, file.getName());
				boolean success = file.renameTo(destFile);
				if (success) {
			        System.out.println("File moved to " + destFile.getAbsolutePath());
			    } else {
			        System.out.println("Failed to move the file: " + file.getName());
			    }
			}
			else if (aftrim.equalsIgnoreCase("xlsx")) {
				Thread.sleep(5000);
				String xlfolder= "D:/temp/xl";
				Thread.sleep(5000);
				File xldire= new File(xlfolder);
				Thread.sleep(5000);
				File destFile = new File(xldire, file.getName());
				boolean success = file.renameTo(destFile);
				if (success) {
			        System.out.println("File moved to " + destFile.getAbsolutePath());
			    } else {
			        System.out.println("Failed to move the file: " + file.getName());
			    }
			}else {
				String extrafolder= "D:/temp/extra";
				Thread.sleep(5000);
				File extradire= new File(extrafolder);
				Thread.sleep(5000);
				File destFile = new File(extradire, file.getName());
				boolean success = file.renameTo(destFile);
				if (success) {
			        System.out.println("File moved to " + destFile.getAbsolutePath());
			    } else {
			        System.out.println("Failed to move the file: " + file.getName());
			    }
			}
			
			
		}
	}

}
