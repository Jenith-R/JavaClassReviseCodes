package day20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SeleniumDropDownMethodClass {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
//		Using SelectBy Index() method
		
		driver.get("https://letcode.in/dropdowns");
		
		WebElement dropDown=driver.findElement(By.id("fruits"));
		
		Select s=new Select(dropDown);
		
		s.selectByIndex(2);
		
//		Using SelectBy Value() method
		
		driver.get("https://letcode.in/dropdowns");
		
		WebElement dropDown1=driver.findElement(By.id("fruits"));
		
		Select s1=new Select(dropDown1);
		
		s1.selectByValue("0");
		
//		Using SelectBy VisibleText() method
		
		driver.get("https://letcode.in/dropdowns");
		
		WebElement dropDown2=driver.findElement(By.id("fruits"));
		
		Select s2=new Select(dropDown2);
		
		s2.selectByVisibleText("Banana");

//		Using SelectBy isMultiple() method
		
		driver.get("https://letcode.in/dropdowns");
		
		WebElement dropDown3=driver.findElement(By.id("fruits"));
		
		Select s3=new Select(dropDown3);
		
		boolean isMul = s3.isMultiple();
		
		System.out.println(isMul);
		
		driver.quit();	
		
		
		
		
		
		
	}

}
