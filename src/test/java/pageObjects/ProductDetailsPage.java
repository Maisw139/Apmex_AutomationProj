package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage {
	
	
	public ProductDetailsPage(WebDriver driver) {
		
		super(driver);
	}
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement addToCartButton;
	
	public void clickAddToCartBtn(){
		
		addToCartButton.click();
		
	}
	
	
	
	
	
	
	

}
