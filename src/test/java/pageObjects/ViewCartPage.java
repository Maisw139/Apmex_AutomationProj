package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ViewCartPage extends BasePage{
	
	public ViewCartPage(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath="//a[normalize-space()='Proceed to Checkout']")
	WebElement proceedToCheckoutbtn;
	
	@FindBy (xpath="//a[normalize-space()='Keep Shopping']")
	WebElement keepShoppingbtn;
	
	@FindBy (xpath="//input[@id='qty-258636']")
	WebElement prodQuantity;
	
	@FindBy (xpath="//a[normalize-space()='Apply A Coupon']")
	WebElement applyCouponlnk;
	
	@FindBy (xpath="//input[@id='cart-promocode']")
	WebElement promoCde;
	
	@FindBy (xpath="//button[@id='btn-cart-promocode']")
	WebElement submitCouponBtn ;
	
	
public void clickproceedToCheckout()
	
	{
	proceedToCheckoutbtn.click();
	
	}
	
public void clickKeepShopping()

{
	keepShoppingbtn.click();

}	
	
	
	
	
	
	
}
