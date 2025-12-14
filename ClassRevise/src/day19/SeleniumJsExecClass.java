package day19;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumJsExecClass {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Win11\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/login/");
		
		Thread.sleep(2000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		WebElement txtUsr = driver.findElement(By.id("email"));
		
		js.executeScript("arguments[0].setAttribute('value','Jenithsurya')",txtUsr);
		
		Thread.sleep(2000);
		
		WebElement txtPass = driver.findElement(By.id("pass"));
		
		js.executeScript("arguments[0].setAttribute('value','Password')", txtPass);
		
		Thread.sleep(2000);
		
		WebElement btn = driver.findElement(By.name("login"));
		
		js.executeScript("arguments[0].click()", btn);
		
		
	}

}
