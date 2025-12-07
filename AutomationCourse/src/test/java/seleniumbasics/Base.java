package seleniumbasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {

	public WebDriver driver; // webdriver is an interface in selenium.
	
	public void initializeBrowser()
	{
		driver = new ChromeDriver(); // chromedriver is a class to open chrome
		driver.get("https://selenium.qabible.in/"); //method to launch url
		driver.manage().window().maximize(); //methods to maximise window
	}
	
	public void closeBrowser()
	{
		//driver.close();  // method used to close current tab
		//driver.quit();   // method used to quit all the tabs
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Base b = new Base();
		b.initializeBrowser();
		b.closeBrowser();

	}

}
