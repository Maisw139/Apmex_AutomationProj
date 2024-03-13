package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.FavoritesPage;
import pageObjects.GoldCategoriesPage;
import pageObjects.GoldCoinsPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.ProductDetailsPage;
import pageObjects.SelectGoldCoinPage;
import testBase.BaseClass;

public class TC_009_AddToFavorites extends BaseClass {
	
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
		
		ProductDetailsPage proddetails= new ProductDetailsPage(driver);
		proddetails.clickAddToFavorites();
		
		//String s1= driver.findElement(By.className("modal-title")).getText();//if we need to get the text on the modal box
		//System.out.println(s1);
		
		driver.findElement(By.className("modal-title"));
		
		//String s2= driver.findElement(By.className("modal-body")).getText();//if we need to get the text on the modal box
		//System.out.println(s2);
		driver.findElement(By.className("modal-body"));
		
		
		proddetails.clickViewFavorites();
		
		FavoritesPage favpage=new FavoritesPage(driver);
		
		
		boolean targetpage=favpage.getFavoritesPageMsg();
		
		Assert.assertEquals(targetpage, true);
		
		
	}
	
	


}
