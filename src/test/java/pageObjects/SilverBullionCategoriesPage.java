package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SilverBullionCategoriesPage extends BasePage {
	
	
public SilverBullionCategoriesPage(WebDriver driver){
		
		super(driver);
	}	
	
@FindBy (xpath="//a[@data-label='Silver']")
WebElement lnkSilverCoinOption;	


public void silverCoinLnk() {
	
	lnkSilverCoinOption.click();
}

}
