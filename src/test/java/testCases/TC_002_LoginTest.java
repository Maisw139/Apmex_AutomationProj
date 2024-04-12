package testCases;



import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass {
	
	@Test (groups= {"Sanity", "Master"})
	public void test_Login()
	{
		logger.info("Starting TC_002_LoginTest");
try {
		
			HomePage hp = new HomePage(driver);
			

			//hp.clickMyAccount();

			hp.clickSignin();
						
			logger.info("Clicked Signin");
			
	        LoginPage lp= new LoginPage(driver);
			
			
			//driver.findElement(By.id("Email")).sendKeys("monisha.mondal@apmex.com");
			//driver.findElement(By.id("Password")).sendKeys("12345678");
			//driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
			
		    //lp.setValidEmail("monisha.mondal@apmex.com");
			//lp.setValidPassword("12345678");
			
			lp.setValidEmail(rb.getString("email1")); // valid email, get it from properties file
			
			logger.info("Providing valid email from config.properties file");

			lp.setValidPassword(rb.getString("password")); // valid password, get it from properties file
             
			logger.info("Providing valid password from config.properties file");
			
			lp.clickLogin();
			
			logger.info("clicked login button");
		
			
			MyAccountPage macc=new MyAccountPage(driver);
			
			boolean targetpage=macc.isMyAccountPageExists();
			
			Assert.assertEquals(targetpage, true);

			
			/*String URL= driver.getCurrentUrl();
			if (URL.contains("https://testsite.apmex.com/account/myaccount"))
			{
				System.out.println("Test passed"+" "+URL );
				
			}
			
			else
			{

				System.out.println("Test failed");
}*/
			
			macc.clickLogout();
			
			logger.info("clicked logout button");
			
}
			
			
catch (Exception e) {
	
	Assert.fail();
}

	}
}

			
			
			
			
