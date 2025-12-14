package day20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class SeleniumVisibilityClass {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();		
		
////	Visibility Methods		
		
		driver.get("https://accounts.zoho.in/signin");
			
		WebElement isEnable = driver.findElement(By.xpath("//button[@id='nextbtn']"));
		
		boolean iE = isEnable.isEnabled();
		
		System.out.println(iE);
			
		boolean iD = isEnable.isDisplayed();
		
		System.out.println(iD);
		
		boolean iS = isEnable.isSelected();
		
		System.out.println(iS);
		
		driver.quit();
		
	}

}
