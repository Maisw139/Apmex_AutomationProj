package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShipToAddressPage extends BasePage{
	
 public ShipToAddressPage (WebDriver driver)	{
	 
	 super (driver);
	 
 }
	
    @FindBy (xpath="//div[contains(@class,'card-select')]//div[1]//header[1]//a[1]//i[1]")
    WebElement address1;
    
    @FindBy (xpath="//a[@onclick=\"OPCCheckout.selectShippingAddress('/OPCCheckout/SelectShippingAddress', '#form-opc-select-shipping');return false;\"]")
    WebElement proceedToPaymentMethod;
    
    public void clickProceedToPaymentMethod() {
    	
    	proceedToPaymentMethod.click();	
        	
        }
    
    public void selectAddress1() {
    	
    address1.click();	
    	
    }
 
 
 
 
 
 
	

}
