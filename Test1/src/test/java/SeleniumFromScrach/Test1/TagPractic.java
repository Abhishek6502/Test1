package SeleniumFromScrach.Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagPractic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// launch chromeDriver
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://www.saucedemo.com");
		
		//locator user name == tag#id
		driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		//locator passsword - tag[attribute = value]
		driver.findElement(By.cssSelector("input[name=password]")).sendKeys("secret_sauce");
		
		//locate login button using tag.value of class name
		driver.findElement(By.cssSelector("input.submit-button")).click();
		
		
		//switch to product
		String currentWindowHandle = driver.getWindowHandle();
		driver.switchTo().window(currentWindowHandle);
		
		// tag.valueClass[attribute=value]
		driver.findElement(By.cssSelector("button.btn[name=add-to-cart-sauce-labs-backpack]")).click();
		
		
		//tag[attribute$=sunString]
		driver.findElement(By.cssSelector("button[name$= light")).click();
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		}

}
