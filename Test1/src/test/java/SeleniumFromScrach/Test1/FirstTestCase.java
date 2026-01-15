package SeleniumFromScrach.Test1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//lunch chrome web browser
		WebDriver driver = new ChromeDriver();
		
		//lunch google web pade
		driver.navigate().to("http://www.google.com");
		
		//capture title of web page and print
		String Title = driver.getTitle();
		System.out.println(" Page Title " + Title);
		
		
		//capture url of the we page
		System.out.println("URL : " + driver.getCurrentUrl());
		
		//capture page sourse
		//System.out.println("Page sourse : " + driver.getPageSource());
;
	}

}
