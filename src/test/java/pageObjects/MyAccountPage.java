package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
      @FindBy(xpath= "//h2[contains(text()[1],'Your Account')]")
      WebElement msgHeading;
      
	@FindBy(xpath="//a[@data-label='Gold']")
	WebElement lnkGold;
	
	@FindBy (xpath="//span[normalize-space()='1 oz American Gold Eagle Coin BU (Random)']")
	WebElement lnkGoldCoin;
	
	@FindBy (linkText="Logout")
	WebElement lnkLogout;
	
	@FindBy (xpath="//a[@data-label='Silver']")
	WebElement lnkSilver;
	
	@FindBy (xpath="//a[@data-label='Platinum']")
	WebElement lnkPlatinum;

	public boolean isMyAccountPageExists()   // MyAccount Page heading display status
	{
		try {
			return (msgHeading.isDisplayed());
		} catch (Exception e) {
			return (false);
		}
	}

	public void clickLogout()
	
	{
	lnkLogout.click();
	
	}
	
	public void clickGold() {
		
		lnkGold.click();
		
	}
	
	public void goldCoin1() {
		
		lnkGoldCoin.click();
	}

	public void clickSilver() {
		
		lnkSilver.click();
		
	}
	
	
	public void clickPlatinum() {
		
		lnkPlatinum.click();
		
	}
	
	
}
