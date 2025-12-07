package seleniumbasics;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebElementCommands extends Base{
	
	public void verifyWebElement()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement textbox = driver.findElement(By.id("single-input-field"));
		textbox.sendKeys("Hello"); // sendKeys -  to input a text
		WebElement button = driver.findElement(By.id("button-one"));
		System.out.println(button.isDisplayed()); // to find whether the given webelement is present or not . return boolean values(true or false).
		System.out.println(button.isEnabled()); // to find whether the given button or webelement is enabled or not . return boolean values(true or false).
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //explicit wait
		wait.until(ExpectedConditions.elementToBeClickable(button));  //explicit wait
		Wait<WebDriver> fluentwait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(5)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class); //fluent wait
		fluentwait.until(ExpectedConditions.elementToBeClickable(button)); //fluent wait
		
		button.click(); //click - to click
		WebElement shwtext = driver.findElement(By.id("message-one"));
		System.out.println(shwtext.getText()); // getText - to get text from webpage
		System.out.println(shwtext.getTagName()); // getTagName -  to get tag name of element
		System.out.println(button.getCssValue("background-color")); // getCssValue - to get css property of an element
		textbox.clear(); // clear() - to remove text from textbox
				
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebElementCommands wc = new WebElementCommands();
		wc.initializeBrowser();
		wc.verifyWebElement();
		wc.closeBrowser();

	}

}
