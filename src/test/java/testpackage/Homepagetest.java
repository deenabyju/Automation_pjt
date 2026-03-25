//@Test(priority=1) method for title verification
//@Test(priority=2) method for drop down handling
//@Test(priority=3) method for add cart

package testpackage;
import org.testng.annotations.Test;
import basepackage.Baseclass;

public class Homepagetest extends Baseclass {

    // Test 1: Verify title
    @Test(priority = 1)
    public void Validation() 
    {
        String exp="Swaglab";
        String act=obj1.title();
        
        if(exp.equals(act))
        {
        	System.out.println("fail");
        }
        else
        {
        	System.out.println("pass");
        }
    }

    // Test 2: Handle drop down
    @Test(priority = 2)
    public void dropdowntest() throws InterruptedException 
    {
        obj.login("standard_user","secret_sauce");
        obj1.drop();
    }

    // Test 3: Add product to cart
    @Test(priority = 3)
    public void Carttest() throws InterruptedException 
    {
        obj1.cart();
    }
}

