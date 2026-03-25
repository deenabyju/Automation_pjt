//	//VERIFY TITLE
//	//HANDLE DROPDOWN
//	//ADD TO CART BUTTON LOCATE
//	//CLICK ON CART ICON

package pagepackage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Homepage {

    WebDriver driver;

    // Locators
   @FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement filter;
   @FindBy(xpath="//option[@value='za']")WebElement a;
   @FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-onesie\"]")WebElement Addtocart;
   @FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement CartIcon;

   // Constructor
    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    
    // Handle drop down
    public void drop() throws InterruptedException
    {
    	filter.click();
    	a.click();
    	Thread.sleep(3000);
        Select select = new Select(filter);
        select.selectByValue("za");
    }

    // Add product to cart & click cart icon
    public void cart() throws InterruptedException
    {
       Addtocart.click();
       CartIcon.click();
       Thread.sleep(3000);
    }
    
    // Verify page title
    public String title() {
        return driver.getTitle();
    }
}
