package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddedItemPage extends BasePage {
	
	public AddedItemPage (WebDriver driver) {
	
	super (driver);
	
	}
	
	@FindBy (xpath="//a[normalize-space()='Checkout Now']")
	WebElement chckOutNowBtn;
	
	@FindBy(xpath="//a[normalize-space()='Begin Checkout']")
	WebElement bgnChckOutBtn;
	
	@FindBy(xpath="//a[normalize-space()='Continue Shopping']")
	WebElement cntShoppingBtn;
	

	
	public void clickchckOutNowBtn() {
		
		chckOutNowBtn.click();
	}
	
    public void clickbgnChckOutBtn() {
		
	bgnChckOutBtn.click();
	}
    
    public void clickcntShoppingBtn() {
		
    	cntShoppingBtn.click();
    	}
	

	
	
	

}
