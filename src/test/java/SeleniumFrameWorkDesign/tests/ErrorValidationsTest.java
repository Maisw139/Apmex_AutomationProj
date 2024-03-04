

package SeleniumFrameWorkDesign.tests;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import SeleniumFrameWorkDesign.pageObjects.CartPage;
import SeleniumFrameWorkDesign.pageObjects.ProductCatalogue;
import SeleniumFrameWorkDesign.testsComponents.BaseTest1;
import SeleniumFrameWorkDesign.testsComponents.Retry1;


public class ErrorValidationsTest extends BaseTest1 
{
	@Test(groups={"ErrorHandling"},retryAnalyzer=Retry1.class)
        public void LoginErrorValidation() throws Throwable
        {
        	//LandingPage lp = 
        	//String productName ="ZARA COAT 3";
        	//String path = System.getProperty("user.dir")+"//reports//index.html";
		    //ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		    //reporter.config().setReportName("Web Automation Results");
		    //reporter.config().setDocumentTitle("Test Results");
		    
        	//ExtentReports extent = new ExtentReports();
        	//lp.loginApplication(null, null);
		    lp.loginApplication("anu@mail.com", "Anubhuti@1982");
        	lp.getErrorMessage();
        	//if()
        	Assert.assertEquals("The email or password provided is incorrect.",lp.getErrorMessage() );
        }
	
   /*     
	@Test
        public void ProductErrorValidation() throws InterruptedException
        {
        	String productName ="ZARA COAT 3";
    		
    		ProductCatalogue productCatalogue= lp.loginApplication("anubhuti1@mail.com", "Anubhuti@1982");    		
    		List<WebElement>products = productCatalogue.getProducts();
    		productCatalogue.addProductToCart(productName);
    		
    		//-------CartPage
    		CartPage cp = productCatalogue.goToCartPage();
    		Boolean match = cp.prodMatch("ZARA COAT 33");
    		Assert.assertFalse(match);
    		
        }
	*/
}

