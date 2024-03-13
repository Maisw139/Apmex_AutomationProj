package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

public AccountRegistrationPage(WebDriver driver) {
	super (driver);
	}
//Elements
@FindBy (name="FirstName")
WebElement txtFirstname;

@FindBy (name="LastName")
WebElement txtLastname;

@FindBy (name="Email")
WebElement txtEmail;

@FindBy (id="Password")
WebElement txtPassword;

@FindBy (id="ConfirmPassword")
WebElement txtConfirmPassword;

@FindBy (id="btn-register-form")
WebElement btnCreateAccount ;

@FindBy (className="page-title")
WebElement msgConfirmation;


//Action Methods

public void setFirstName (String fname) {
	txtFirstname.sendKeys(fname);
}
	
public void setLastName (String lname) {
		txtLastname.sendKeys(lname);
}

public void setEmail (String email) {
	txtEmail.sendKeys(email);
}

public void setPassword (String password) {
	txtPassword.sendKeys(password);
}
	
public void setConfirmPassword (String password) {
	txtConfirmPassword.sendKeys(password);
}	
 
public void clickCreatebtn() {
	btnCreateAccount.click();
}
	


public String getConfirmationMsg() {
	
	try {
		return (msgConfirmation.getText());
	}
			catch (Exception e) {
				
				return (e.getMessage());
			}
			
		}
				
	
}








