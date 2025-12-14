package day22;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumWindowHandleClass {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		WebElement search = driver.findElement(By.name("q"));
		
		search.sendKeys("Mobiles");
		
		WebElement confirmSearch = driver.findElement(By.xpath("//button[@type='submit']"));
		
		confirmSearch.click();
		
		String mainPage = driver.getWindowHandle();
		
		Set<String> allPages = driver.getWindowHandles();
		
		for(String cp:allPages) {
			
			if(!(mainPage.equals(allPages))) {
				
				driver.switchTo().window(cp);
			}
			
		}
		
		driver.findElement(By.xpath("//div[text()='POCO C71 (Cool Blue, 128 GB)']")).click();
		
		Thread.sleep(2000);
			
		driver.switchTo().window(mainPage);
		
		driver.quit();
	}

}
