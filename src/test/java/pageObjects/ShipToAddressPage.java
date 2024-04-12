package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShipToAddressPage extends BasePage{
	
 public ShipToAddressPage (WebDriver driver)	{
	 
	 super (driver);
	 
 }
 
 
    @FindBy (xpath="//input[@id='FirstName']")
    WebElement firstName;
    
    @FindBy (xpath="//input[@id='LastName']")
    WebElement lastName;
    
    @FindBy (xpath="//input[@id='Add1']")
    WebElement streetAddress;
    
    @FindBy (xpath="//input[@id='City']")
    WebElement city;
    
    @FindBy (xpath="//select[@id='State']")
    WebElement state;
    
    @FindBy (xpath="//input[@id='Zip']")
    WebElement zip;
    
    @FindBy (xpath="//input[@id='PrimaryPhone']")
    WebElement phNumber;
    
    
    @FindBy (xpath="//button[normalize-space()='Save Address']")
    WebElement saveAddress;
    
    @FindBy (xpath="//div[contains(@class,'card-select')]//div[1]//header[1]//a[1]//i[1]")
    WebElement address1;
    
    @FindBy (xpath="//a[@onclick=\"OPCCheckout.selectShippingAddress('/OPCCheckout/SelectShippingAddress', '#form-opc-select-shipping');return false;\"]")
    WebElement proceedToPaymentMethod;
    
    
    
    public void enterFirstName() {
    	
    	firstName.sendKeys("Shila");
    }
    
   public void enterLastName() {
    	
    	lastName.sendKeys("Mondal");
    }
 
 
  public void enterStreetAddress() {
 	
	 streetAddress.sendKeys("9643 Wright Drive");
 }
 
 public void enterCityName() {
 	
 	city.sendKeys("Manvel");
 }
 
 
public void enterState() {
 	
 	state.sendKeys("Texas");
 }


public void enterZip() {
	
	zip.sendKeys("77578");
}
 
 
 public void enterPhNumber() {
 	
 	phNumber.sendKeys("1111111111");
 }
 
 
 public void clickSaveAddress() {
	 
	 saveAddress.click();
 }
 
 
    
 public void clickProceedToPaymentMethod() {
    	
    	proceedToPaymentMethod.click();	
        	
        }
    
    
    public void selectAddress1() {
    	
    address1.click();	
    	
    }
 
 
 
 
 
 
	

}
