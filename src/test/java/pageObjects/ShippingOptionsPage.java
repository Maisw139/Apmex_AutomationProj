package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShippingOptionsPage extends BasePage {
	
 public ShippingOptionsPage (WebDriver driver)	{
 super (driver);
 }
 
 @FindBy (xpath="//a[normalize-space()='Review Your Order']")
 WebElement btnReviewYourOrder;
 
 
 public void clickReviewYourOrder() {
	 
	 btnReviewYourOrder.click();
	 
	 
	 
 }
	
	

}
