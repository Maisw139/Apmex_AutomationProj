package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderSuccessPage extends BasePage {
	
	
	public OrderSuccessPage (WebDriver driver) {
		
		super (driver);
	}
 
	@FindBy (xpath="//span[@id='sa_header_text']")
	WebElement thankYouTxt;
	
	@FindBy (xpath="//h2[normalize-space()='Your order has been submitted.']")
	WebElement orderSubmitTxt;
	
	
	public boolean isThankYouPageExists()   // Order success Page heading display status
	{
		try {
			return (thankYouTxt.isDisplayed());
		} catch (Exception e) {
			return (false);
		}
	}
	
	
	public boolean isOrderSubmitTxtExists()   // Order success Page heading display status
	{
		try {
			return (orderSubmitTxt.isDisplayed());
		} catch (Exception e) {
			return (false);
		}
	}
	
	
}
