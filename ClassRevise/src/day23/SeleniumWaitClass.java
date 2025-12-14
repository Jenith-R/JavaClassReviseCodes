package day23;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumWaitClass {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
////		Implicit Wait Syntax
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); 
			
		WebElement txtUsr = driver.findElement(By.id("login"));
		
		txtUsr.sendKeys("jenith");
		
		WebElement txtPass = driver.findElement(By.id("pass"));
		
		txtPass.sendKeys("Jenith@123");
		
		WebElement btn = driver.findElement(By.name("login"));
		
		btn.click();
		
////		WebDriver Wait Syntax(For Clicking the Login Button)

		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(5));
		
		w.until(ExpectedConditions.elementToBeClickable(By.name("login")));
				
		WebElement btnLogin = driver.findElement(By.name("login"));
		
		btnLogin.click();
		
////		FluentWait Syntax(For Clicking the Login Button)
		
		FluentWait<WebDriver> fw=new FluentWait(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(2)).ignoring(Exception.class);
		
		fw.until(ExpectedConditions.elementToBeClickable(By.name("login")));

		WebElement btLogin = driver.findElement(By.name("login"));
		
		btLogin.click();

		
		
		
		
		
		
		
	}

}
