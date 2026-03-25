package testpackage;

import java.io.IOException;

import org.testng.annotations.Test;

import basepackage.Baseclass;

public class Cartpagetest extends Baseclass{
	@Test
	
	public void formtest() throws InterruptedException
	{
		obj.login("standard_user","secret_sauce");
		obj1.cart();
		obj2.check();
		obj2.form("deena","byju","123456");
		
	}
	@Test
	public void screenshottest() throws IOException
	{
		obj2.screenshotpgm();
	}

}
