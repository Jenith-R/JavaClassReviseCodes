package day16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumClassExe1 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chromedriver","‪C:\\Users\\Win11\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.get("https://www.facebook.com/login/");
		
		Thread.sleep(2000);
		
		WebElement user = driver.findElement(By.id("email"));
		user.sendKeys("jenithsurya93@gmail.com");
		
		Thread.sleep(2000);
		
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("Jpeanvii@1417");
		
		Thread.sleep(2000);
		
		WebElement login = driver.findElement(By.id("loginbutton"));
		login.click();
		
		Thread.sleep(2000);
		

	}

}
