package day18;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumAlertClass {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Win11\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
////	Alert Interface	- Alert Box	
		
		driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[@id='alertBox']")).click();
		
		Thread.sleep(2000);
		
		Alert a=driver.switchTo().alert();
		
		a.accept();
		
////	Alert Interface	- Confirm Box		
		
		driver.findElement(By.xpath("//button[@id='confirmBox']")).click();
		
		Thread.sleep(2000);
		
		a.dismiss();
		
////	Alert Interface - Prompt Box		
		
		driver.findElement(By.xpath("//button[@id='promptBox']")).click();
		
		Thread.sleep(2000);
		
		a.sendKeys("Hello! Please Enter your Name");
		
		a.accept();
		
		}

}
