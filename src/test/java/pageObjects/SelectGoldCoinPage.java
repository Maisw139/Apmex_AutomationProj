package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectGoldCoinPage extends BasePage {
	
public SelectGoldCoinPage(WebDriver driver) {
		
		super (driver);
	}	

@FindBy (xpath="//div[@class='grid-view']//img[@title='2023 1 oz American Gold Eagle BU']")
WebElement goldcoin1 ;

public void clickGoldCoin1() {
	
	goldcoin1.click();
}

}
