package day16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumClassExe2 {

	public static void main(String[] args) throws InterruptedException {
		
System.setProperty("webdriver.chromedriver","‪C:\\Users\\Win11\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.get("https://www.redbus.in/");
		
		Thread.sleep(2000);
		
		WebElement fromsearch = driver.findElement(By.xpath("//div[text()='From']"));
		
		fromsearch.click();

		Thread.sleep(2000);
		
		WebElement boarding = driver.findElement(By.xpath("//input[\"Value=''\"]"));
		
		boarding.sendKeys("Thanjavur");
		
		Thread.sleep(3000);
		
		WebElement from = driver.findElement(By.xpath("//div[text()='New Bus Stand, Thanjavur']"));
				
		from.click();
		
		Thread.sleep(3000);
		
		WebElement tosearch = driver.findElement(By.xpath("//input[\"value=''\"]"));
		
		tosearch.sendKeys("Chennai");
		
		Thread.sleep(3000);
		
		WebElement todes = driver.findElement(By.xpath("//div[text()='Koyambedu, Chennai']"));
		
		todes.click();
		
		Thread.sleep(2000);
		
		WebElement womenoption = driver.findElement(By.id("switch"));
		
		womenoption.click();
		
		Thread.sleep(2000);
		
		WebElement gotitoption = driver.findElement(By.xpath("//button[text()='Got it']"));
		
		gotitoption.click();
		
		Thread.sleep(2000);
		
		WebElement search = driver.findElement(By.xpath("//button[text()='Search buses']"));
		
		search.click();
		
		Thread.sleep(2000);
		
		WebElement dateTomorrow = driver.findElement(By.xpath("//button[text()='Tomorrow']"));
		
		dateTomorrow.click();
		
		Thread.sleep(2000);
		
		WebElement body = driver.findElement(By.tagName("body"));
		
		body.sendKeys(Keys.ARROW_DOWN);
//		
//		for(int i = 0; i < 10; i++) {
//			
//            body.sendKeys(Keys.PAGE_DOWN);
//            
//            Thread.sleep(2000);
//        }
		
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}

}
