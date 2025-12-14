package day20;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumScrollClass {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.selenium.dev/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
//		Using ScrollDown method		
		
		WebElement scrollDown = driver.findElement(By.xpath("//h2[text()='Support the Selenium Project']"));
		
		js.executeScript("arguments[0].scrollIntoView(true)", scrollDown);
		
//		Using ScroolUp method		
		
		Thread.sleep(2000);
		
		WebElement scrollUp = driver.findElement(By.xpath("//h1[\"text()='Selenium automates browsers. That's it!'\"]"));
		
		js.executeScript("arguments[0].scrollIntoView(false)", scrollUp);

		driver.quit();
		
	}

}
