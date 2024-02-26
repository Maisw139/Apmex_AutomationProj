package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class GoldCoinsPage extends BasePage {
	
	
public GoldCoinsPage(WebDriver driver){
		
		super(driver);
	}
	
@FindBy (xpath="//span[normalize-space()='Gold Coins']")
WebElement lnkGoldCoin;	


public void goldCoin() {
	
	lnkGoldCoin.click();
}

}
