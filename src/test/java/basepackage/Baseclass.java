package basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


import pagepackage.Cartpage;
import pagepackage.Homepage;
import pagepackage.Swaglogin;

public class Baseclass {
	
	public static WebDriver driver;
	public Swaglogin obj;
	public Homepage obj1;
	public Cartpage obj2;
	
	@BeforeClass
	public void setup() {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
				
	}
   
	@BeforeMethod
	public void objmethod()
	{
		obj=new Swaglogin(driver); //can be used in every @test method in the test class(SwagTestlogin)
		obj1=new Homepage(driver);                          
		obj2=new Cartpage(driver);
	}

}
