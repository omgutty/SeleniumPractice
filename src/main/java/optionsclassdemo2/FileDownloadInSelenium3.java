package optionsclassdemo2;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownloadInSelenium3 {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions opt = new ChromeOptions();

		Map<String, String> settings = new HashMap<String, String>();

		String location = System.getProperty("user.dir") + "/DownloadedFiles/";

		settings.put("download.default_directory", location);

		opt.setExperimentalOption("prefs", settings);

		WebDriver driver = new ChromeDriver(opt);

		driver.get("https://the-internet.herokuapp.com/download");

		File src = new File(location);

		int numberOfFilesBeforeDownload = src.listFiles().length;

		System.out.println("number of files before download" + numberOfFilesBeforeDownload);

		File[] f = src.listFiles();

		if (numberOfFilesBeforeDownload > 0) {
			for (File c : f) {
				c.delete();
				Thread.sleep(2000);
				if (c.delete()) 
				{
					System.out.println(c.getName() + " deleted successfully");
				} else {
					System.out.println("Failed to delete " + c.getName());
				}
			}
			System.out.println("Exisiting files are deleted");
		}

		//System.out.println("Number of files before download " + numberOfFilesBeforeDownload);

		driver.findElement(By.xpath("//a[text()='random_data.txt']")).click();
		Thread.sleep(2000);

		// wait untill file downloaded, max wait 30 seconds,
		int maxtwait = 30;
		int minwait = 0;
		int numberOfFilesAfterDownload = numberOfFilesBeforeDownload;

		while (minwait < maxtwait) {
			numberOfFilesAfterDownload = src.listFiles().length;
			if (numberOfFilesAfterDownload > numberOfFilesBeforeDownload) {
				System.out.println(minwait);
				break;
			}
			Thread.sleep(1000);
			minwait++;
		}

		System.out.println("Number of files after download " + numberOfFilesAfterDownload);

		if (numberOfFilesAfterDownload > numberOfFilesBeforeDownload) {
			System.out.println("File Downloaded");
		} else {
			System.out.println("File Could Not Download");
		}

		driver.quit();
	}

}
