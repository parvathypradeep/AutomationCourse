package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptExecutorSample extends Base {

	public void verifyJavaScript() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");

		WebElement showMessageButton = driver.findElement(By.xpath("//button[@id='button-one']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;  // casting
		js.executeScript("arguments[0].click();", showMessageButton); //used to click
		js.executeScript("window.scrollBy(0,350)", ""); //used to scroll , 0-x axis , 350-y axis
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaScriptExecutorSample js = new JavaScriptExecutorSample();
		js.initializeBrowser();
		js.verifyJavaScript();
		js.closeBrowser();

	}

}
