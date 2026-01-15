package SeleniumFromScrach.Test1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
	// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver","/Users/apple/Downloads/chromedriver");
		System.setProperty("webdriver.chrome.driver","/Users/apple/Downloads/chromedriver");

		
		WebDriver driver = new ChromeDriver();
		
		
		//open sauce demo web page
		driver.get("https://www.saucedemo.com");;
		
		//locator username By Id
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		//locator  password
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		//locator login button
		driver.findElement(By.className("submit-button")).click();
		
		//switch to currWindoeHandle
		String currWindowHandle=driver.getWindowHandle();
		driver.switchTo().window(currWindowHandle);
		
		//if I target specific word of the text
		
		//driver.findElement(By.partialLinkText("Bolt")).click();
		
		List<WebElement> elementList = driver.findElements(By.partialLinkText("Sauce"));
		System.out.println("Elementlist size: " + elementList.size());
		
	
	}

}



