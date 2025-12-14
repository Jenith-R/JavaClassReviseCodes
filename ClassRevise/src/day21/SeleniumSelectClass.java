package day21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SeleniumSelectClass {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		
		WebDriver driver=new ChromeDriver() ;
		
		driver.manage().window().maximize();
		
		driver.get("https://letcode.in/dropdowns");
		
		WebElement dropDown = driver.findElement(By.id("superheros"));
		
		Select s=new Select(dropDown);
		
		s.selectByIndex(18);
		
		s.selectByValue("bp");
		
		s.selectByVisibleText("Spider-Man");
		
////	Using isMultiple method
		
		boolean b = s.isMultiple();
		
		System.out.println(b);
		
////	Using deselect method		
		
//		s.deselectByIndex(18);
//		
//		s.deselectByValue("bp");
//		
//		s.deselectByVisibleText("Spider-Man");
		
		
////	Using deSelectAll method	
		
//		s.deselectAll();
		
////	Using getFirstSelected method		
		
		WebElement firstSelectedOption = s.getFirstSelectedOption();
		
		System.out.println(firstSelectedOption.getText());
		
////	Using getAllSelectedOption method		
		
		List<WebElement> allSelectedOptions = s.getAllSelectedOptions();
		
		for(WebElement x:allSelectedOptions) {
			
			System.out.println(x.getText());
		}
		
////	Using getOptions
		
		List<WebElement> options = s.getOptions();
		
		for(WebElement o:options) {
			
			System.out.println(o.getText());
		}
		
		driver.quit();
		
	}

}
