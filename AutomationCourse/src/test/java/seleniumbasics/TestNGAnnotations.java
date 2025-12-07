package seleniumbasics;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotations {

	@Test
	public void sampleTest()
	{
		System.out.println("This is a sample test");
	}
	
	@BeforeMethod
	public void beforeMethod() 
	{
		System.out.println("This is a before method");
	}
	
	@AfterMethod
	public void afterMethod() 
	{
		System.out.println("This is a after method");
	}
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("This is a before class");
	}
	
	@AfterClass
	public void afterClass()
	{
		System.out.println("This is a after class");
	}
	
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("This is a before test");
	}
	
	@AfterTest
	public void afterTest()
	{
		System.out.println("This is a after test");
	}
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("This is a before suite");
	}
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("This is a after suite");
	}
}
