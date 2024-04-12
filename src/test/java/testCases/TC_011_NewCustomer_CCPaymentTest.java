package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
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

public class TC_011_NewCustomer_CCPaymentTest extends BaseClass {
	
	
	@Test (groups= {"Regression", "Master"})  //grouping the test cases
	public void test_NewCustomer_CCPayment() 
	
	{
		
		logger.info("Starting TC_001_AccountRegistrationTest.");
		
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
		
		accpage.clickPlatinum();
		
		SearchProductPage srchprod= new SearchProductPage(driver);
		
		srchprod.enterPlatinumProduct();
		
		srchprod.clickSearchBtn();
		
		ProductDetailsPage proddetails= new ProductDetailsPage(driver);
		proddetails.clearProdQuantity();
		proddetails.enterProdQuantity();
		
		proddetails.clickAddToCartBtn();
		
		AddedItemPage addedprod= new AddedItemPage(driver);
		
		addedprod.clickcntShoppingBtn();
		
        accpage.clickSilver();
		
		srchprod.enterSilverProduct();
		
		srchprod.clickSearchBtn();
		
	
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
		
		paymentPg.clickCreditCard();
		
		//paymentPg.ClickAddNewCreditCard();
		
		Thread.sleep(2000);
		
		paymentPg.ClickCCHolderName();
		paymentPg.ClearCCHolderName();
		paymentPg.EnterCCHolderName();
		
		paymentPg.ClickOnCCNumber();
		WebElement ele1=driver.findElement(By.id("braintree-hosted-field-number"));
		Actions act1= new Actions(driver);
		act1.sendKeys(ele1, "4111 1111 1111 1111").build().perform();
		
		
		paymentPg.ClickOnCCExpiryDate();
		WebElement ele2=driver.findElement(By.id("braintree-hosted-field-expirationDate"));
		Actions act2= new Actions(driver);
		act2.sendKeys(ele2, "09/29").build().perform();
		
		
		paymentPg.ClickOnCvvCode();
		WebElement ele3=driver.findElement(By.id("braintree-hosted-field-cvv"));
		Actions act3= new Actions(driver);
		act3.sendKeys(ele3, "999").build().perform();
		
		
		paymentPg.creditCardclickProceedToShipping();
		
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

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


