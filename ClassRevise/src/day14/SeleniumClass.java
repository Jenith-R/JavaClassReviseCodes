package day14;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumClass {

	public static void main(String[] args) {
		
////	Browser Configuration
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Win11\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
////	Launching the Browser	
		
		WebDriver driver=new ChromeDriver(); 
		
	// To Import we use Cntrl+shft+O
		
////	To Maximize the Browser
		
		driver.manage().window().maximize();
		
////	To Open the URL of Application
		
		driver.get("https://www.facebook.com/login/");

////	To get the Title of the Given Application

		String title=driver.getTitle();
		System.out.println("Title of Given Application: "+title);
		
////	To get the URL of given Application		
		
		String currentUrl=driver.getCurrentUrl();
		System.out.println("URL of Given Application: "+currentUrl);
//
////// 	To Close the Current Tab of the Application
//		
//		driver.close();
//		
//////	To Close all the Tab of the Application		
//		
//		driver.quit();
//		
	}

}
