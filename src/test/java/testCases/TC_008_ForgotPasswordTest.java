package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.ForgotPasswordPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC_008_ForgotPasswordTest extends BaseClass {
	
	

	@Test (groups= {"Sanity", "Master"})
	public void test_ForgotPassword() {
		
			HomePage hp = new HomePage(driver);
			hp.clickSignin();

			LoginPage lp = new LoginPage(driver);
			lp.clickForgotPassword();
			
			ForgotPasswordPage fpwdp=new ForgotPasswordPage(driver);
			fpwdp.enterEmail();
			fpwdp.clickSubmit();
			
			
			String pwdresetmsg= fpwdp.getPwdResetLinkMsg();
			
			if (pwdresetmsg.contains("A password reset link has been sent to your email.")) {
				
				Assert.assertTrue(true);
			}
			
			else {
				
				Assert.assertTrue(false);
			}
	
	
	
	}	
	
	
	

}
