package seleniumbasics;

public class BrowserCommands extends Base{
	
	public void verifyCommands()
	{
		String title = driver.getTitle(); //getTitle() method is used to get title
		System.out.println(title);
		String url = driver.getCurrentUrl(); // to get current url
		System.out.println(url);
		String handleId = driver.getWindowHandle(); // used to get id from a single window
		System.out.println(handleId);
		String source = driver.getPageSource(); // to get source code of current page
		System.out.println(source);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BrowserCommands bc = new BrowserCommands();
		bc.initializeBrowser();
		bc.verifyCommands();
		bc.closeBrowser();

	}

}
