package seleniumbasics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingFrames extends Base{
	
	public void verfyFrame()
	{
		driver.navigate().to("https://demoqa.com/frames");
		List <WebElement> iframe = driver.findElements(By.tagName("iframe"));
		System.out.println(iframe.size()); // size() - used to find total no: of frames
		WebElement frame1 = driver.findElement(By.id("frame1"));
		driver.switchTo().frame(frame1); // switchTo() - control of driver switched to a frame
		WebElement text = driver.findElement(By.id("sampleHeading"));
		System.out.println(text.getText());
		driver.switchTo().defaultContent(); // to return back to default content
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HandlingFrames hf = new HandlingFrames();
		hf.initializeBrowser();
		hf.verfyFrame();
		hf.closeBrowser();

	}

}
