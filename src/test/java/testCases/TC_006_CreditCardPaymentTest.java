package testCases;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AddedItemPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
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

public class TC_006_CreditCardPaymentTest extends BaseClass {
	
	

	@Test (groups= {"Sanity", "Master"})
	public void test_CreditCardPayment() throws InterruptedException
	
	
	{
		logger.info("Starting TC_006_CreditCardPaymentTest");
		
		try {
		
		    HomePage hp = new HomePage(driver);
			hp.clickSignin();
						
			logger.info("Clicked Signin");
			
	        LoginPage lp= new LoginPage(driver);
	        lp.setValidEmail(rb.getString("email2")); // valid email, get it from properties file
			logger.info("Providing valid email from config.properties file");
			lp.setValidPassword(rb.getString("password2")); // valid password, get it from properties file
            logger.info("Providing valid password from config.properties file");
			lp.clickLogin();
			logger.info("clicked login button"); 
			
//MyAccountPage 
			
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
			
			/*ShipToAddressPage shiptoaddress=new ShipToAddressPage(driver);
			shiptoaddress.clickProceedToPaymentMethod();
			
			
			ReviewOrderPage rvwpage=new ReviewOrderPage(driver);
		    
			
			PaymentPage paymentPg=new PaymentPage(driver);*/
			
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
			
			Thread.sleep(5000);
			
			paymentPg.clickBankWire();
			
			Thread.sleep(5000);
			
			paymentPg.clickCreditCard();
			
			Thread.sleep(20000);
			
			paymentPg.ClickAddNewCreditCard();
			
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
			
	
