package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.GoldCategoriesPage;
import pageObjects.GoldCoinsPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.ProductDetailsPage;
import pageObjects.SelectGoldCoinPage;
import testBase.BaseClass;

public class TC_010_PriceAlertTest extends BaseClass {
	
	@Test (groups= {"Sanity", "Master"})
	
	public void test_AddToFavorites() {
		
		
		HomePage hp = new HomePage(driver);
		

		//hp.clickMyAccount();

		hp.clickSignin();
					
		logger.info("Clicked Signin");
		
        LoginPage lp= new LoginPage(driver);
        
        lp.setValidEmail(rb.getString("email1")); // valid email, get it from properties file
		
		logger.info("Providing valid email from config.properties file");

		lp.setValidPassword(rb.getString("password")); // valid password, get it from properties file
         
		logger.info("Providing valid password from config.properties file");
		
		lp.clickLogin();
		
		logger.info("clicked login button");
		
		
		GoldCategoriesPage gold= new GoldCategoriesPage(driver);
		gold.goldCoinLnk();
		
		GoldCoinsPage coin=new GoldCoinsPage(driver);
		coin.goldCoin();
		
		SelectGoldCoinPage coin1=new SelectGoldCoinPage(driver);
		coin1.clickGoldCoin1();
		
		ProductDetailsPage prodpage= new ProductDetailsPage (driver);
		
		prodpage.clickPriceAlert();
		
		driver.findElement(By.className("modal-title"));
		
		prodpage.clearMyPrice();
		prodpage.enterMyPrice();
		prodpage.clickTxtMsgBox();
		prodpage.enterPhNumber();
		prodpage.clickAddAlertBox();;
		
		driver.findElement(By.xpath("//div[@id='modal-alertme']//div[@class='modal-header']"));
		
		boolean targetpage=prodpage.getPriceAlertMsg();
		
		Assert.assertEquals(targetpage, true);
		
		
		}		

}
