

package SeleniumFrameWorkDesign.tests;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import SeleniumFrameWorkDesign.pageObjects.CheckOutPage1;
import SeleniumFrameWorkDesign.pageObjects.LandingPage1;
import SeleniumFrameWorkDesign.pageObjects.OrderInfoPage;
import SeleniumFrameWorkDesign.pageObjects.PlaceOrderPage;
import SeleniumFrameWorkDesign.pageObjects.PlaceOrderPage_MobView;
//import Automation.Pageobjects.LandingPage;
//import Automation.Pageobjects.MyAccount;
//import Automation.Pageobjects.ProductCatalogue;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import rahulshettacademy1.pageobjects.CartPage;
//import rahulshettacademy1.pageobjects.CheckOutPage;
//import rahulshettacademy1.pageobjects.ConfirmationPage;
//import rahulshettacademy1.pageobjects.LandingPage;
//import rahulshettacademy1.pageobjects.ProductCatalogue;
//import rahulshettyacademy1.TestComponents.BaseTest;
//import Automation2.TestComponents.BaseTest;
import SeleniumFrameWorkDesign.pageObjects.ProductCatalogue;
import SeleniumFrameWorkDesign.pageObjects.ProductPage;
import SeleniumFrameWorkDesign.testsComponents.BaseTest1;
import SeleniumFrameWorkDesign.testsComponents.Listeners1;
//import rahulshettyacademy1.tests.DataProvider;
public class SubmitOrderTest extends BaseTest1
{
	
	
	@Test(dataProvider="getData",groups= {"Purchase","ErrorHandling"})

	public  void submitOrder(HashMap<String,String> input) throws Throwable
	{
		ProductPage prodPg=new ProductPage(driver);
		LandingPage1 lp = launchApplication();
		
		//CheckOutPage1 chkOut = new CheckOutPage1(driver);
		
		lp.setLoginCredentials(input);
		ProductCatalogue productCatalogue = lp.loginApplication();
		
		//productCatalogue.getProductByName(input.get("product"));
		//prodPg.setProductQty();
		
		
		CheckOutPage1 chkOut=productCatalogue.getProductByName(input.get("product"));
		
		
		System.out.println("Purchase Order details");
		System.out.println(input.get("email"));
		System.out.println(input.get("password"));
		System.out.println(input.get("product"));
		
		Listeners1.extentTest.get().log(Status.INFO,MarkupHelper.createLabel(" ****  SUBMIT ORDER VERIFICATION ****",ExtentColor.RED));
		
		//PlaceOrderPage poPage = chkOut.gotoPlaceOrdePage();
		PlaceOrderPage_MobView poPage_MobVw = chkOut.gotoPlaceOrdePage();
		
		poPage_MobVw.setAddrDetails(input);
		poPage_MobVw.setCCDetails(input);
		OrderInfoPage ordinfopage= poPage_MobVw.PlaceOrder();
		Listeners1.extentTest.get().log(Status.PASS,"      Verified Order placed for Prod "+input.get("product"));
		
		//OrderInfoPage ordinfopage=poPage.PlaceOrder(); 
		//ordinfopage.closeFeedbackPopup();
		ordinfopage.closeOrderTrackingPopup();
		//obj.waitForAjaxControls(10);
		//Thread.sleep(500);
		
		String mssg = ordinfopage.mssgSubmit();
			
		Assert.assertEquals(mssg, "Your order has been submitted.");
		
		Listeners1.extentTest.get().log(Status.PASS,"      Verified Order placed for Prod "+input.get("product"));
		
	
	}	
		
		@DataProvider 
		public Object[] getData() throws IOException
		{
			//return new Object[][] {{"anubhuti1@mail.com", "Anubhuti@1982","ZARA COAT 3"},{"anubhuti1@mail.com", "Anubhuti@1982","adidas original"}};
			List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//SeleniumFrameWorkDesign//data//PurchaseOrder.json");
			//return new Object [][]{{data.get(0)},{data.get(1)}};
			//return new Object [][]{{data.get(0)},{data.get(1)}};
			return new Object [] {data.get(0)};
		}
}







//*********************************************************************************************************************************
	//	MyAccount myacct=lp.loginApplication("Anubhooti.Sharma@apmex.com", "August!1982");
		
		//myacct.printLinks();
		//LandingPage lp=new LandingPage(driver);
		//lp.goTo();
		
		//ProductCatalogue productCatalogue= lp.loginApplication("Anubhooti.Sharma@apmex.com", "August!1982");
		
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
	/*
		List<WebElement>products = productCatalogue.getProducts();
		productCatalogue.addProductToCart(productName);
		
		//-------CartPage
		CartPage cp = productCatalogue.goToCartPage();
		Boolean match = cp.prodMatch(productName);
		Assert.assertTrue(match);
			
		//-------- Checkout page
		CheckOutPage chkOut= cp.goToCheckout();
		chkOut.getCountry("Ind");
		ConfirmationPage cnfrmPage= chkOut.goToConfirmationPage();
				
		// -------------Confirmation page			
		String message = cnfrmPage.verifyConfirmationMessage();
		Assert.assertTrue(message.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		//driver.close();
		*/			
	



/*
 * COPIED FRM BULLLION TO PASTE HERE 
public  void submitOrder(HashMap<String,String> input) throws Throwable
{
	LandingPage1 lp = launchApplication();
	AbstractComponentsBDC obj = new AbstractComponentsBDC(driver) ; 
	CheckOutPage1 chkOut = new CheckOutPage1(driver);
    
	ProductPage prodPg=new ProductPage(driver);
	
    //ProductCatalogue productCatalogue = lp.loginApplication(input.get("email"),input.get("password") );
	lp.setLoginCredentials(input);
	
	ProductCatalogue productCatalogue = lp.loginApplication();
	productCatalogue.getProductByName(input.get("product"));

	prodPg.setProductQty();
	
	System.out.println("Purchase Order details");
	System.out.println(input.get("email"));
	System.out.println(input.get("password"));
	System.out.println(input.get("product"));

	Listeners1.extentTest.get().log(Status.INFO,MarkupHelper.createLabel(" ****  SUBMIT ORDER VERIFICATION ****",ExtentColor.RED));
	
	
	//Assert.assertEquals(prodTitle, cartSum.getProdTitle());
	
	//Listeners1.extentTest.get().log(Status.INFO,"     2 . Cart Total is "+cartTotal);
	
	
	PlaceOrderPage poPage = chkOut.gotoPlaceOrdePage();
	poPage.setAddrDetails(input);
	
	poPage.setCCDetails(input);
	
	// OrderInfoPage ordinfopage;
	
	OrderInfoPage ordinfopage=poPage.PlaceOrder(); 
	
	ordinfopage.closeFeedbackPopup();
	//obj.waitForAjaxControls(10);
	//Thread.sleep(500);
	String mssg = ordinfopage.mssgSubmit();
		
	Assert.assertEquals(mssg, "Your Order Has Been Submitted");
	
	Listeners1.extentTest.get().log(Status.PASS,"      Verified Order placed for Prod "+input.get("product"));
	
}*/



