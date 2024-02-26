package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReviewOrderPage extends BasePage{
	
	
	public ReviewOrderPage (WebDriver driver) {
		
		super (driver);
	}
	
	@FindBy (xpath="//a[@href='/opc/buy/payment'][normalize-space()='Edit']")
	WebElement btnPaymentEdit;
	
	
	@FindBy (xpath="//a[@class='btn btn-primary btn-lg spacing-base']")
	WebElement btnPlaceYourOrder;
	
	
	
public void clickPaymentEditBtn() {
		
	btnPaymentEdit.click();
	}
	
	

public void clickPlaceYourOrder() {
		
	btnPlaceYourOrder.click();
	}

}
