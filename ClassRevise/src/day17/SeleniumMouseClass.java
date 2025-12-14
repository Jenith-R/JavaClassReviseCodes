package day17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SeleniumMouseClass {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chromedriver", "C:\\Users\\Win11\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
////	For Mouse Over Action
		
//		driver.get("https://www.shopclues.com/wholesale.html?srsltid=AfmBOoo9RfSDViKra7tBaCB4mB7RYzECqaxBcTEVjjRFShYDJXC8QwSf");
//		
//		Thread.sleep(2000);
//		
//		WebElement mobileoption = driver.findElement(By.xpath("//a[text()='Mobiles & More']"));
//		
//		Thread.sleep(3000);
//		
		Actions a=new Actions(driver);
//		
//		a.moveToElement(mobileoption).perform();
		
		
////	For Double Click Action		
		
//		driver.get("https://www.google.com/");
//		
//		Thread.sleep(2000);
//		
//		WebElement click = driver.findElement(By.xpath("//a[text()='Gmail']"));
//		
//		a.doubleClick(click).perform();
		
		
		
//// 	For Right Click Action		
		
//		driver.get("https://www.google.com/");
//		
//		Thread.sleep(2000);
//		
//		WebElement rclick = driver.findElement(By.xpath("//a[text()='Gmail']"));
//		
//		a.contextClick(rclick).perform();

////	For Drag and Drop Action
		
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		Thread.sleep(3000);
		
		WebElement src = driver.findElement(By.id("credit1"));
		
		WebElement des = driver.findElement(By.id("loan"));
		
		Thread.sleep(2000);
		
		a.dragAndDrop(src,des).perform();
		
		Thread.sleep(2000);
		
		WebElement src1 = driver.findElement(By.id("fourth"));
		
		WebElement des1 = driver.findElement(By.id("amt8"));
		
		Thread.sleep(2000);
		
		a.dragAndDrop(src1, des1).perform();
	}

}
