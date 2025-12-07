package seleniumbasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingFileUpload extends Base{
	
	public void fileUploadUsingSendKeysa()
	{
		driver.navigate().to("https://demo.guru99.com/test/upload/");
		WebElement ChoseFile = driver.findElement(By.id("uploadfile_0"));
		ChoseFile.sendKeys("C:\\Users\\User\\eclipse-workspace\\AutomationCourse\\src\\test\\resources\\ParvathyPResume.pdf.pdf");
		WebElement clk = driver.findElement(By.id("terms")); // checkbox button
		clk.click();
		WebElement submt = driver.findElement(By.id("submitbutton"));  // submit button
		submt.click();
	}
	
	public void verifyFileUploadUsingRobot() throws AWTException
	{
		driver.navigate().to("https://www.ilovepdf.com/pdf_to_word");
		WebElement selectpdfbutton = driver.findElement(By.id("pickfiles"));
		selectpdfbutton.click();
		StringSelection ss = new StringSelection("C:\\Users\\User\\eclipse-workspace\\AutomationCourse\\src\\test\\resources\\ParvathyPResume.pdf.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null); // null since we dont have clipboard ownership
		Robot r=new Robot();
		r.delay(2500); // delay - robot class method , 2500 is milliseconds
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingFileUpload hu = new HandlingFileUpload();
		hu.initializeBrowser();
		//fle.fileUploadUsingSendKeysa();
		try {
			hu.verifyFileUploadUsingRobot();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		hu.closeBrowser();

	}

}
