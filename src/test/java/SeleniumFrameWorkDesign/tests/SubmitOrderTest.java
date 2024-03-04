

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
import SeleniumFrameWorkDesign.pageObjects.CheckOutPage1;
import SeleniumFrameWorkDesign.pageObjects.LandingPage1;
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
import SeleniumFrameWorkDesign.testsComponents.BaseTest1;
//import rahulshettyacademy1.tests.DataProvider;
public class SubmitOrderTest extends BaseTest1
{
	
	
	@Test(dataProvider="getData",groups= {"Purchase","ErrorHandling"})

	public  void submitOrder(HashMap<String,String> input) throws Throwable
	//public void submitOrder(HashMap<String,String> input) throws Throwable
	{
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.manage().window().maximize();
		
		//String productName ="ZARA COAT 3";
		
		LandingPage1 lp = launchApplication();
		
		//CheckOutPage1 chkOut = new CheckOutPage1(driver);
		
		ProductCatalogue productCatalogue = lp.loginApplication(input.get("email"),input.get("password") );
		CheckOutPage1 chkOut=productCatalogue.getProductByName(input.get("product"));
		
		
		//ProductCatalogue productCatalogue = lp.loginApplication("anubhooti.sharma@apmex.com","August!1982" );
		//productCatalogue.getProductByName("1");
		
		
		System.out.println("Purchase Order details");
		System.out.println(input.get("email"));
		System.out.println(input.get("password"));
		System.out.println(input.get("product"));
		
	
		//PlaceOrderPage poPage = chkOut.gotoPlaceOrdePage();
		PlaceOrderPage_MobView poPage_MobVw = chkOut.gotoPlaceOrdePage();
		poPage_MobVw.PlaceOrder();
		//System.out.println("email");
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
	
}