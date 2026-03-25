package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swaglogin {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"user-name\"]")WebElement username;
	@FindBy(xpath="//*[@id=\"password\"]")WebElement password;
	@FindBy(xpath="//*[@id=\"login-button\"]")WebElement loginbtn;
	
	
	public Swaglogin(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	
	public void login(String un,String pass) throws InterruptedException
	{
		username.sendKeys(un);
		password.sendKeys(pass);
		loginbtn.click();
		Thread.sleep(3000);
	}
	public String url_validation() {
		return (driver.getCurrentUrl());
		
	}


	
	

	

}
