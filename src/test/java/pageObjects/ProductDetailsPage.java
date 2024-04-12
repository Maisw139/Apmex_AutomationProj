package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage {
	
	
	public ProductDetailsPage(WebDriver driver) {
		
		super(driver);
	}
	
	@FindBy (xpath="(//input[@name='qty'])")
	WebElement prodQuantityBox;
	
	@FindBy(xpath="//a[@class='cta add-to-cart-button-detail-view']")
	WebElement addToCartButton;
	
	@FindBy (xpath="//a[normalize-space()='Add to Favorites']")
	WebElement addToFavorites;
	
	@FindBy (xpath="//a[normalize-space()='View All Favorites Items']")
	WebElement viewFavorites;
	
	
	
	@FindBy (xpath="//a[normalize-space()='Price Alert']")
	WebElement priceAlertLnk;
	
	
	@FindBy (xpath="//input[@id='YourPrice']")
	WebElement myPrice;
	
	
	@FindBy (xpath="//input[@id='chkTextMarketAlert']")
	WebElement txtMsgBox;
	
	
	@FindBy (xpath="//button[normalize-space()='Add Alert']")
	WebElement addAlertBox;
	
	
	@FindBy (xpath="//input[@id='PhoneNumber']")
	WebElement phNumber;
	
	@FindBy (xpath="//p[contains(text(),'Your Price Alert has been successfully set! We wil')]")
	WebElement priceAlertMsg;
	
	
	public void clearProdQuantity() {
		
		prodQuantityBox.clear();
	}
	
	
	
	
	public void enterProdQuantity() {
		
		
		prodQuantityBox.sendKeys("3");
	}
	
	public void clickAddToCartBtn(){
		
		addToCartButton.click();
		
	}
	
	
	public void clickAddToFavorites() {
		
		addToFavorites.click();
		
	}
	
	
	public void clickViewFavorites() {
		
		viewFavorites.click();
		
	}
	
	
	public void clickPriceAlert() {
		
		
		priceAlertLnk.click();
	}
	
	
	public void clearMyPrice() {
		
		
		myPrice.clear();
	}
	
	
	public void enterMyPrice() {
		
		
		myPrice.sendKeys("1900");
	}
	
	
	public void clickTxtMsgBox() {
		
		txtMsgBox.click();
	}
	
	
	public void clickAddAlertBox() {
		
		addAlertBox.click();
	}
	
	
	public void enterPhNumber() {
		
		phNumber.sendKeys("7853935508");
	}
	
	
public boolean getPriceAlertMsg() {
		
		try {
			return (priceAlertMsg.isDisplayed());
		}
				catch (Exception e) {
					
					return (false);
				}
				
			}
	
	
	
	

}
