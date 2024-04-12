package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage{
	
public PaymentPage (WebDriver driver) {
		
		super (driver);
	}

@FindBy(xpath=("//span[normalize-space()='PayPal']"))
WebElement payPalOption;
	
@FindBy (xpath=("//span[contains(text(),'Bank Wire')]"))
WebElement bankWireOption;

@FindBy (xpath=("//header[contains(@class,'drawer-header')]//div/span[contains(text(),'Paper Check')]"))
WebElement paperCheckOption;

@FindBy (xpath=("//div[@class='span-7']"))         //(xpath=("//span[contains(text(),'Credit Card')]"))
WebElement creditCardOption;

@FindBy(xpath="//a[@onclick=\"OPCCheckout.selectShippingAddress('/OPCCheckout/SelectShippingAddress', '#form-opc-select-shipping');return false;\"]")
WebElement proceedToPaymentBtn;

@FindBy (xpath="//form[@id='form-opc-payment-6']//a[@class='btn btn-primary'][normalize-space()='Proceed to Shipping Method']")
WebElement paperCheckProceedToShipping;

@FindBy(xpath="//form[@id='form-opc-payment-2']//a[@class='btn btn-primary'][normalize-space()='Proceed to Shipping Method']")
WebElement bankWireProceedToShipping;

@FindBy (xpath="(//button[normalize-space()='Proceed to Shipping Method'])[1]")//(//a[@class='card-select-header-title'])[1]
WebElement creditCardProceedToShipping;

@FindBy (xpath="//div[@class='card-select-card new-address']//address")    //(xpath="//div[@class='checkout']//p[1]")
WebElement addNewCreditCard;

@FindBy (xpath="//input[@id='card-holder-name-1']")
WebElement ccHolderName;

@FindBy (xpath= "(//iframe[@id='braintree-hosted-field-number'])[1]")
WebElement creditCardNumber;

@FindBy (xpath="//iframe[@id='braintree-hosted-field-expirationDate']")
WebElement creditCardExpiryDate;

@FindBy (xpath="//div[@id='card-verification-code-1']")
WebElement cvvCode;

@FindBy (xpath="(//a[@class='card-select-header-title'])[1]")
WebElement existingCC;


public void clickpayPalOption() {
	
	payPalOption.click();
}



public void clickPaperCheck() {
	
	paperCheckOption.click();
}

public void clickBankWire() {
	
    bankWireOption.click();
}


public void clickCreditCard() {
	
    creditCardOption.click();
    
}

public void clickExistingCC() {
	
	existingCC.click();
}


public void ClickAddNewCreditCard() {
	
	addNewCreditCard.click();
	
	
}


public void ClickCCHolderName() {
	
	ccHolderName.click();
	
}

public void ClearCCHolderName() {
	
	ccHolderName.clear();
	
}


public void EnterCCHolderName() {
	
	ccHolderName.sendKeys("Shila Mondal");
	
}


public void ClickOnCCNumber() {
	
	creditCardNumber.click();
	
}


public void ClickOnCCExpiryDate() {
	
	creditCardExpiryDate.click();
}


public void ClickOnCvvCode() {
	
	
	cvvCode.click();
}



public void paperCheckclickProceedToShipping() {
	
	paperCheckProceedToShipping.click();
	
}


public void bankWireclickProceedToShipping() {
	
bankWireProceedToShipping.click();

}
	
	
public void creditCardclickProceedToShipping() {
		
creditCardProceedToShipping.click();
	
}


public void clickProceedToPayment() {
	
	proceedToPaymentBtn.click();
	
}





}



