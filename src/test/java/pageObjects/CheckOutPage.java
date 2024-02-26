package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckOutPage extends BasePage {
	
	public CheckOutPage (WebDriver driver) {
		
		super(driver);
	}

	@FindBy (xpath="//a[@href='/opc/buy/payment'][normalize-space()='Edit']")
	WebElement editPayment;
	
	public void clickEditPayment() {
		
		editPayment.click();
		
		
	}
	
	
}
