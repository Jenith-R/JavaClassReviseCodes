package day15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumClassOne {

	public static void main(String[] args) throws InterruptedException {
		
////	Browser Configuration
		
		System.setProperty("webdriver.chromedriver", "C:\\Users\\Win11\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
////	Launching Browser

		WebDriver driver=new ChromeDriver();
		
////	Maximize window
		
		driver.manage().window().maximize();

////	Open URL using Navigate method		
		
		driver.navigate().to("https://www.facebook.com/login/");
		
////	To wait 
		
		Thread.sleep(2000);
		
////	To Navigate Forward Page

		driver.navigate().forward();

		Thread.sleep(2000);

////	To Navigate Backward Page
		
		driver.navigate().back();
		
		Thread.sleep(2000);

////	To Refresh the Page
		
		driver.navigate().refresh();
		
		
////	To Launch the URL using Get Method(Mainly used in Real Projects)				
		
		driver.get("https://www.saucedemo.com/");
		
////	To find the Elements in URL(using ID and Name Locators)
	
		WebElement txtUser = driver.findElement(By.id("user-name"));
		txtUser.sendKeys("standard_user");		
		
		WebElement txtPass = driver.findElement(By.name("password"));
		txtPass.sendKeys("secret_sauce");
	}

}
