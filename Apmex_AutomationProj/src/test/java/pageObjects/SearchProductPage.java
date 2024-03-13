package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchProductPage extends BasePage {
	
	
	public SearchProductPage (WebDriver driver) {
		
		super (driver);
	}
	
	
	@FindBy (name="q")
	WebElement searchBox;
	
	
	@FindBy (className="search-btn")
	WebElement searchBtn;
	
	
	public void enterSilverProduct()
	{
		searchBox.sendKeys("94632");	
		
	}
	
	public void enterPlatinumProduct()
	{
		searchBox.sendKeys("212157");	
		
	}
	
	
	
	
	public void clickSearchBtn() {
	
		searchBtn.click();
		
	}
	
	
	
	

}
