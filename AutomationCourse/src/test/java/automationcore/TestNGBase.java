package automationcore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestNGBase {
	
	public WebDriver driver; // webdriver is an interface in selenium.
	
	@BeforeMethod
	public void initializeBrowser()
	{
		driver = new ChromeDriver(); // chromedriver is a class to open chrome
		driver.get("https://www.saucedemo.com"); //method to launch url
		driver.manage().window().maximize(); //methods to maximise window
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		//driver.close();  // method used to close current tab
		//driver.quit();   // method used to quit all the tabs
	}

}
