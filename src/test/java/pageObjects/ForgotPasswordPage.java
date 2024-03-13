package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotPasswordPage extends BasePage {
	
	public ForgotPasswordPage(WebDriver driver) {
	
	super (driver);

}
	
	@FindBy (xpath="//input[@id='Email']")
	WebElement emailAddress;
	
	
	@FindBy (xpath="//button[normalize-space()='Submit']")
	WebElement submitBtn;
	
	@FindBy (xpath="//strong[contains(text(),'A password reset link has been sent to your email.')]")
	WebElement pwdResetLink;
	
	
	
	
	public void enterEmail() {
		
		emailAddress.sendKeys("monisha.mondal@apmex.com");
		
	}
	
	
	public void clickSubmit() {
	
		submitBtn.click();
		
		
	}
	
	
public String getPwdResetLinkMsg() {
    	
    	try {
    		return (pwdResetLink.getText());
    	}
    	catch (Exception e) {
    		
    		return (e.getMessage());
    	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}	
	
	
	
	
	
	
}
