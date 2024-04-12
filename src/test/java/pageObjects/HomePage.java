package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver){
		
		super(driver);
	}
	
	//Web Elements
	
	@FindBy(xpath="//a[normalize-space()='Create Account']")
	WebElement createacc;
	
	@FindBy(linkText="Sign In")// sign in link 
	WebElement linkSignin;
	
	@FindBy(xpath="//li[normalize-space()='The email or password provided is incorrect.']")
	WebElement invdSignin;
	
	
		
		
		
	
	//Action methods
	
	public void clickCreateAccount() 
	
	{
		createacc.click();
		
	}
	
    public void clickSignin() 
	
	{
		linkSignin.click();
	}

    
    public String getInvalidMsg() {
    	
    	try {
    		return (invdSignin.getText());
    	}
    	catch (Exception e) {
    		
    		return (e.getMessage());
    	}
    	
    	
    }
    
    
    

}
