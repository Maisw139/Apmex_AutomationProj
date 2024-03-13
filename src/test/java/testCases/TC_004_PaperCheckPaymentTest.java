package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AddedItemPage;
import pageObjects.GoldCategoriesPage;
import pageObjects.GoldCoinsPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.OrderSuccessPage;
import pageObjects.PaymentPage;
import pageObjects.ProductDetailsPage;
import pageObjects.ReviewOrderPage;
import pageObjects.SelectGoldCoinPage;
import pageObjects.ShipToAddressPage;
import pageObjects.ShippingOptionsPage;
//import pageObjects.ViewCartPage;
import testBase.BaseClass;

public class TC_004_PaperCheckPaymentTest extends BaseClass {
	
	
	@Test (groups= {"Sanity", "Master"})
	public void test_PaperCheckPayment()
	{
		logger.info("Starting TC_004_PaperCheckPaymentTest");

		try {
			HomePage hp = new HomePage(driver);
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
			proddetails.clickAddToCartBtn();
			
			AddedItemPage addedprod= new AddedItemPage(driver);
			addedprod.clickchckOutNowBtn();
			
			
			ShipToAddressPage shipAddress=new ShipToAddressPage(driver);
			ReviewOrderPage rvwpage=new ReviewOrderPage(driver);
			PaymentPage paymentPg=new PaymentPage(driver);
			
			String URL=driver.getCurrentUrl();
			
			if(URL.contains("https://testsite.apmex.com/opc/buy/shipping")) {
			
			shipAddress.clickProceedToPaymentMethod();
			
			}
			
			else if(URL.contains("https://testsite.apmex.com/opc/buy/revieworder")) {
				
				 rvwpage.clickPaymentEditBtn();
				 
				 
			}
			
			
			
			
			paymentPg.clickpayPalOption();
			
			paymentPg.clickPaperCheck();
			
			
			
			
			
			paymentPg.paperCheckclickProceedToShipping();
			
			
			ShippingOptionsPage shipping=new ShippingOptionsPage(driver);
			shipping.clickReviewYourOrder();
			
			
			rvwpage.clickPlaceYourOrder();
			
			OrderSuccessPage ordersuccess=new OrderSuccessPage(driver);
			
			boolean targetpage=ordersuccess.isThankYouPageExists();
			Assert.assertEquals(targetpage, true);
		}
			
			catch (Exception e) {
				Assert.fail();
			}
			
			

	


}

	
}
