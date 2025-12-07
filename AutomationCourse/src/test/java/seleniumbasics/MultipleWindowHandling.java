package seleniumbasics;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class MultipleWindowHandling  extends Base{
	
	public void verifyMultipleWindow()
	{
		driver.navigate().to("https://demo.guru99.com/popup.php");
		String ParentId = driver.getWindowHandle(); // current window id
		System.out.println(ParentId);
		WebElement clickbutton = driver.findElement(By.xpath("//a[text()='Click Here']"));
		clickbutton.click();
		Set <String> handleIds = driver.getWindowHandles(); // to navigate from one window to another
		System.out.println(handleIds);
		Iterator <String> it = handleIds.iterator(); // iterator - iterate through each window
		while(it.hasNext()) // hasNext - whether another element is present or not
		{
			String currentId = it.next();
			if(!currentId.equals(ParentId))
			{
				driver.switchTo().window(currentId); // driver control goes to 2nd window
				WebElement emailTextfield = driver.findElement(By.name("emailid"));
				emailTextfield.sendKeys("abc@gmail.com");
				WebElement submit = driver.findElement(By.name("btnLogin"));
				submit.click();
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultipleWindowHandling wh = new MultipleWindowHandling();
		wh.initializeBrowser();
		wh.verifyMultipleWindow();
		wh.closeBrowser();
	}

}
