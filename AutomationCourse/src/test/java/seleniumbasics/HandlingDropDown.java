package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDown extends Base{
	
	public void VerifyDropDown()
	{
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement dropdown = driver.findElement(By.id("dropdowm-menu-1"));
		Select sl = new Select(dropdown);
		//sl.selectByIndex(2);
		//sl.selectByValue("python");
		sl.selectByVisibleText("Python");
	}
	
	public void VerifyCheckBox()
	{
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement chk = driver.findElement(By.xpath("//input[@value='option-1']"));
		chk.click();
		chk.click();

	}
	
	public void VerifyRadioButton()
	{
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement radio = driver.findElement(By.xpath("//input[@value='green']"));
		radio.click();
		System.out.println(radio.isSelected()); //  to find whether the given checkbox or radio button is selected or not . return boolean values(true or false).
		//WebElement radio1 = driver.findElement(By.xpath("//input[@value='blue']"));
		//radio1.click();
				
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HandlingDropDown hd = new HandlingDropDown();
		hd.initializeBrowser();
		//hd.VerifyDropDown();
		//hd.VerifyCheckBox();
		hd.VerifyRadioButton();
		hd.closeBrowser();

	}

}
