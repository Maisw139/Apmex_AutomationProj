package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.AddedItemPage;
import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import pageObjects.OrderSuccessPage;
import pageObjects.PaymentPage;
import pageObjects.ProductDetailsPage;
import pageObjects.ReviewOrderPage;
import pageObjects.SearchProductPage;
import pageObjects.ShipToAddressPage;
import pageObjects.ShippingOptionsPage;
import pageObjects.ViewCartPage;
import testBase.BaseClass;

public class TC_013_NewCustomer_PaperCheckPaymentTest extends BaseClass {
	
	
		
		@Test (groups= {"Regression", "Master"})  //grouping the test cases
		public void test_NewCustomer_PaperCheckPayment() 
		
		{
			
			logger.info("Starting TC_013_NewCustomer_PaperCheckPaymentTest .");
			
			try {
		
			HomePage hp= new HomePage(driver);
			hp.clickSignin();
			hp.clickCreateAccount();
			logger.info("Clicked Create Account button to fill out the registration form.");
			
			AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
			
			
	        logger.info("Providing customer details.");
			
			regpage.setFirstName(randomString().toUpperCase());
			regpage.setLastName(randomString().toUpperCase());
			regpage.setEmail(randomString()+"@apmex.com");// randomly generated the email
			String password=randomAlphaNumeric();
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			
			Thread.sleep(20000);
			regpage.clickCreatebtn();
			logger.info("Clicked Create Account button to finish the registration.");
			
			MyAccountPage accpage=new MyAccountPage(driver);
			
			accpage.clickSilver();
			
			SearchProductPage srchprod= new SearchProductPage(driver);
			
			srchprod.enterSilverProduct();
			
			srchprod.clickSearchBtn();
			
			ProductDetailsPage proddetails= new ProductDetailsPage(driver);
			proddetails.clickAddToCartBtn();
			
			AddedItemPage addedprod= new AddedItemPage(driver);
			
			addedprod.clickcntShoppingBtn();
			
	        accpage.clickPlatinum();
			
			srchprod.enterPlatinumProduct();
			
			srchprod.clickSearchBtn();
			
			
			proddetails.clearProdQuantity();
			proddetails.enterProdQuantity();
			
			proddetails.clickAddToCartBtn();
			
	        addedprod.clickbgnChckOutBtn();
			
			ViewCartPage viewcart=new ViewCartPage(driver);
			viewcart.clickproceedToCheckout();
			
			ShipToAddressPage shiptoaddress=new ShipToAddressPage(driver);
			
			shiptoaddress.enterFirstName();
			shiptoaddress.enterLastName();
			shiptoaddress.enterStreetAddress();
			shiptoaddress.enterCityName();
			
			WebElement state=driver.findElement(By.xpath("//select[@id='State']"));
			
			Select stateName=new Select (state);
			stateName.selectByVisibleText("Texas");
			
			shiptoaddress.enterZip();
			shiptoaddress.enterPhNumber();
			shiptoaddress.clickSaveAddress();
			
			PaymentPage paymentPg=new PaymentPage(driver);
			paymentPg.clickPaperCheck();
			
			paymentPg.paperCheckclickProceedToShipping();
			
			ShippingOptionsPage shipping=new ShippingOptionsPage(driver);
			shipping.clickReviewYourOrder();
			ReviewOrderPage rvwpage=new ReviewOrderPage(driver);
			
			rvwpage.clickPlaceYourOrder();
			
	        OrderSuccessPage ordersuccess=new OrderSuccessPage(driver);
			
			boolean targetpage=ordersuccess.isOrderSubmitTxtExists();
			Assert.assertEquals(targetpage, true);
		}
			
			catch (Exception e) {
				Assert.fail();
			}
			
			

			
		}
			
			

	}



