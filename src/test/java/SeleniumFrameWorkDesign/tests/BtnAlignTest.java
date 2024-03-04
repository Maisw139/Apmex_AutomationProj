package SeleniumFrameWorkDesign.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import SeleniumFrameWorkDesign.pageObjects.LandingPage1;
import SeleniumFrameWorkDesign.pageObjects.ProductCatalogue;
import SeleniumFrameWorkDesign.testsComponents.BaseTest1;
import SeleniumFrameWorkDesign.testsComponents.Listeners1;

//This test is for 

public class BtnAlignTest extends BaseTest1
{


	@Test(dataProvider="getData")
	public  void SrchPage(HashMap<String,String> input) throws Throwable
	//public void submitOrder(HashMap<String,String> input) throws Throwable
	{
	
			LandingPage1 lp = launchApplication();
	
			//CheckOutPage1 chkOut = new CheckOutPage1(driver);
	
			ProductCatalogue productCatalogue = lp.loginApplication(input.get("email"),input.get("password") );	
			productCatalogue.ApplyFilters();
			//productCatalogue.getProducts();
			try
			{
				productCatalogue.compareProd();
				Listeners1.extentTest.get().log(Status.PASS," Verified Cart button Alignment on page ");
			}
			catch(Exception Ex)
			{
				Ex.printStackTrace();
				Listeners1.extentTest.get().log(Status.FAIL," Check for misaligned button in trace  ");
			}
			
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
