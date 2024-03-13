package testCases;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC_007_BrokenLinksTest extends BaseClass {
	
	@Test (groups= {"Sanity", "Master"})
	public void test_BrokenLinks()
	{
		logger.info("Starting TC_007_BrokenLinksTest");

		
			HomePage hp = new HomePage(driver);
			hp.clickSignin();
						
			logger.info("Clicked Signin");
			
	        LoginPage lp= new LoginPage(driver);
	        lp.setValidEmail(rb.getString("email1")); // valid email, get it from properties file
			logger.info("Providing valid email from config.properties file");
			lp.setValidPassword(rb.getString("password")); // valid password, get it from properties file
            logger.info("Providing valid password from config.properties file");
			lp.clickLogin();
			logger.info("clicked login button");
			
			
			List<WebElement> links=driver.findElements(By.tagName("a"));
			System.out.println(links.size());
			
			int brokenlinks=0;
			
			for(WebElement linkElement:links)
			{
				String hrefAttValue=linkElement.getAttribute("href");
				
				if(hrefAttValue==null || hrefAttValue.isEmpty())
				{
					System.out.println("Href attribute is null or empty.Not possible to check link");
					continue;
				}
				
				try
				{
					URL linkurl=new URL(hrefAttValue);
					HttpURLConnection conn=(HttpURLConnection)linkurl.openConnection();
					conn.connect();
					if(conn.getResponseCode()>=400)
					{
						System.out.println(hrefAttValue+"======>Broken link<======");
						brokenlinks++;
					}
					else 
					{
						System.out.println(hrefAttValue+"======>NOT Broken link");
					}
				}
				catch(Exception e){}
			}
			
			System.out.println("Total number of broken links:"+brokenlinks);
			
			
			
			

}
}
