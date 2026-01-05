package brokenlink;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import helper.Utility;

public class brokenimages {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver = Utility.startBrowser("https://selectorshub.com/xpath-practice-page/");

		List<WebElement> listofimages = driver.findElements(By.xpath("//img[@src]"));

		System.out.println(listofimages.size());

		for (WebElement img : listofimages) {
			String imagename = img.getAttribute("src");
			System.out.println("Image name is : " + imagename);
			try {
			URL imageurl= new URL(imagename);
			

			
				HttpURLConnection imageconnection = (HttpURLConnection) imageurl.openConnection();

				imageconnection.setConnectTimeout(2000);
				imageconnection.connect();
				int i = imageconnection.getResponseCode();
				System.out.println("Image name:  " + imagename + " response : " + i);

			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			Thread.sleep(2000);

		}
	}

}
