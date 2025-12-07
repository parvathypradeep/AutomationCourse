package seleniumbasics;

import org.openqa.selenium.By;

public class Locators extends Base{

	public void verifyLocators()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		driver.findElement(By.id("button-one")); //findElement - used to find a single element. By - is a class that has locators
		driver.findElement(By.className("clearfix")); // to find locator using classname
		driver.findElement(By.tagName("div")); // to find element using tagName
		driver.findElement(By.name("description")); // to find element using name
		driver.findElement(By.linkText("Simple Form Demo")); // to find link using linkText
		driver.findElement(By.partialLinkText("Simple")); //to find link using link text by giving partial text
		
		driver.findElement(By.cssSelector("button[id='button-one']"));  //to find element using css selector
		
		//  /html/body/section/div/div/div[2]/div[1]/div/div[2]/form/button - absolute Xpath
		
		driver.findElement(By.xpath("//button[@id='button-one']"));  //relative Xpath
		
		driver.findElement(By.xpath("//button[text()='Show Message']")); //xpath using text() method
		
		driver.findElement(By.xpath("//button[starts-with(text(),'Show ')]")); //used when element text is lengthy
		
		driver.findElement(By.xpath("//button[@id='button-one' and @type='button']")); //using AND
		
		driver.findElement(By.xpath("//button[@id='button-one' or @id='button-one-electronics']"));  // using OR
		
		driver.findElement(By.xpath("//div[contains (text(), 'Single Input Field')]//parent::div[@class='card']"));   //  parent-used to locate element using parent element
		
		driver.findElement(By.xpath("//div[@class='card']//child::button[@id='button-one']"));  //  child-used to locate element using child element
		
		driver.findElement(By.xpath("//button[@id='button-one']//following::div[@class='card']"));  // following-used to locate all elements under the targeted element
		
		driver.findElement(By.xpath("//button[@id='button-one']//preceding:: div[@class='card']"));  // preceding-used to locate all elements above the targeted element
		
		driver.findElement(By.xpath("//button[@id='button-one']//ancestor::div"));  // ancestor- used to locate all ancestor(parent) elements above the targeted element
		
		driver.findElement(By.xpath("//div[@class='card']//descendant::div"));  //descendant-used to locate all child elements under the targeted element
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locators lc = new Locators();
		lc.initializeBrowser();
		lc.closeBrowser();
	}

}
