package day23;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumWebTable {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");		
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		
		WebElement webTable = driver.findElement(By.xpath("//table[@id='customers']"));
		
		List<WebElement> tableRows = webTable.findElements(By.tagName("tr"));
		
		for(int i=0;i<tableRows.size();i++) {
			
			WebElement row = tableRows.get(i);
	//		System.out.println(row.getText());
			
			List<WebElement> header = row.findElements(By.tagName("th"));
			
			for(int j=0;j<header.size();j++) {
				
				WebElement tableHeader = header.get(j);
				System.out.println(tableHeader.getText());
				
			}
			List<WebElement> tableData = row.findElements(By.tagName("td"));
			
			for(int k=0;k<tableData.size();k++) {
				
				WebElement data = tableData.get(k);
				
				System.out.println(data.getText());
				
			}
			
			
		}
		driver.quit();
	}

}
