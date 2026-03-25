package testpackage;
import org.testng.annotations.Test;
import basepackage.Baseclass;


public class Swagtestlogin extends Baseclass {

	
	@Test(priority=1)
	public void  loginvalidation() throws InterruptedException
	{
		obj.login("standard_user","secret_sauce");
		
	}
	
	@Test(priority=2)
	public void logincheck()
	{
		String expurl="https://www.saucedemo.com/";  //login page url
		String acturl=obj.url_validation();
		
		if(expurl.equals(acturl))
		{
			System.out.println("login failed");
		}
		else
		{
			System.out.println("login successful");
		}
	}
	
	
}
