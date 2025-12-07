package seleniumbasics;

public class NavigationClass extends Base{
	
	public void navigateCommands()
	{
		driver.navigate().to("https://www.amazon.in/"); // used to navigate from one site to another site
		driver.navigate().back(); //used to navigate back to main url/site.
		driver.navigate().forward(); // used to navigate to previous site
		driver.navigate().refresh(); // used to refresh the site
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		NavigationClass nc = new NavigationClass();
		nc.initializeBrowser();
		nc.navigateCommands();
		nc.closeBrowser();

	}

}
