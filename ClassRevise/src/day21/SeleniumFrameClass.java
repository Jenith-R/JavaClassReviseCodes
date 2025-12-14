package day21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumFrameClass {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://letcode.in/frame");
		
		driver.switchTo().frame("firstFr");
		
		WebElement fName = driver.findElement(By.name("fname"));
		
		fName.sendKeys("Jenith");
		
//		WebElement lName = driver.findElement(By.name("lname"));
		
//		lName.sendKeys("R");
		
		WebElement element = driver.findElement(By.xpath("//iframe[@src='innerframe']"));
		
		driver.switchTo().frame(element);
		
		WebElement mail = driver.findElement(By.name("email"));
		
		mail.sendKeys("jenithsurya93@gmail.com");
		
////	Using parentFrame method		
		
		driver.switchTo().parentFrame();
		
		WebElement lName = driver.findElement(By.name("lname"));
		
		lName.sendKeys("R");	
		
		Thread.sleep(2000);

////	Using defaultContent method

		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//button[text()='Watch tutorial']")).click();
		
		Thread.sleep(2000);
		
		driver.quit();
		
		
	}

}
