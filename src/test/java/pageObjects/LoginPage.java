package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class LoginPage extends BasePage {
	
	public LoginPage (WebDriver driver) {
		
		super(driver);
	}
	//Web elements
	
	@FindBy(id="Email")
	//@FindBy(name="Email")
	WebElement txtValidEmail;

	//@FindBy(xpath="//*[@id='Password'])") //"//input[@id='Password']"
	@FindBy(id="Password")
	WebElement txtValidPassword;

	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement btnLogin;
	
	@FindBy (xpath="//h2[normalize-space()='Welcome Back!']") 
	WebElement pageMsgConfirmation;
	
	
	@FindBy (xpath="//a[normalize-space()='Forgot your password?']")
	WebElement forgotPassword;
	
	
	
	
	//Action Methods
	




	public void setValidEmail(String email) {
		
		txtValidEmail.sendKeys(email);
	}
	
	


	public void setValidPassword(String password) {
		txtValidPassword.sendKeys(password);
	}

	public void clickLogin() {
		btnLogin.click();
	}

	
	
	
	public String getPageMsg() {
		
		try {
			return (pageMsgConfirmation.getText());
		}
				catch (Exception e) {
					
					return (e.getMessage());
				}
				
			}

	
	public void clickForgotPassword() {
		
		forgotPassword.click();
		
		
		
	}
	
	
	
	
	

}
