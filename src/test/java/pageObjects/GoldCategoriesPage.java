package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class GoldCategoriesPage extends BasePage {
	
public GoldCategoriesPage(WebDriver driver){
		
		super(driver);
	}	
	
@FindBy (xpath="//a[@data-label='Gold']")
WebElement lnkGoldCoinOption;	


public void goldCoinLnk() {
	
	lnkGoldCoinOption.click();
}
	
	

}
