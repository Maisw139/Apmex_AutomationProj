package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass {
	
	@Test (groups= {"Regression", "Master"})  //grouping the test cases
	public void test_account_Registration() 
	
	{
		
		logger.info("Starting TC_001_AccountRegistrationTest.");
		try {
		HomePage hp= new HomePage(driver);
		hp.clickSignin();
		hp.clickCreateAccount();
		logger.info("Clicked Create Account button to fill out the registration form.");
		
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		/*regpage.setFirstName("Monisha");
		regpage.setLastName("Mondal");
		regpage.setEmail("monisha.mondalmaiti@apmex.com");
		regpage.setPassword("12345678");
		regpage.setConfirmPassword("12345678");*/
		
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
		
		
		
		String confmsg= regpage.getConfirmationMsg();
        logger.info("verifying customer registration");
		
		if(confmsg.equals("Welcome to APMEX!"))
		{
			
			logger.info("test passed..");
			Assert.assertTrue(true);
	
		}
		else
		{
			logger.warn("customer registration is not successful");
			logger.error("test failed..");
			Assert.assertTrue(false);
			
		}
		
		
		}
		catch(Exception e)
		{
			
			Assert.fail();
		}
		logger.info("********* finished TC_001_AccountRegistrationTest ******");	
	}
	
}
