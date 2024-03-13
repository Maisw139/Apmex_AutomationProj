package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FavoritesPage extends BasePage {
	
	
	public FavoritesPage(WebDriver driver) {
		
		super (driver);
	}
	
	@FindBy (xpath="//h1[normalize-space()='Favorites']") 
	WebElement pageFavoritesConfirmation;
	
	
	
public boolean getFavoritesPageMsg() {
		
		try {
			return (pageFavoritesConfirmation.isDisplayed());
		}
				catch (Exception e) {
					
					return (false);
				}
				
			}
	
	
	
	
	
	
	
	
	
}
