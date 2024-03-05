




package SeleniumFrameWorkDesign.pageObjects;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFrameWorkDesign.AbstractComponents.AbstractComponents1;
//import rahulshettyacademy1.AbstractComponents.AbstractComponent;


public class LandingPage1 extends AbstractComponents1 
{

	

	/*	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	public ProductCatalogue loginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;		
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
		
	}
	
	public String getErrorMessage()
	{
		
		waitForElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	*/
	    WebDriver driver;
	    private String email;
		private String password;
	    
	    
	    
		public LandingPage1(WebDriver driver)
		{
			super(driver);
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath="//a[normalize-space()='Sign In'] | (//a[@title='My Account']//*[name()='svg'])[1]")
		//a[normalize-space()='Sign In']
		//@FindBy(css="a[title='Login']|xpath=(//a[@title='My Account']//*[name()='svg'])[1]")
		WebElement Acct;

		//@FindBy(xpath="(//a[@title='My Account']//*[name()='svg'])[1]")
		//WebElement Mob_Acct;
		
		// This will have locator of products
		By Acct_Link= By.cssSelector("a[title='Login']"); 
		//By.xpath("//span[@class='icon-profile select ']");

		
		@FindBy(id="Email")
		WebElement userEmail;
		
		@FindBy(id="Password")
		WebElement passwordEle;
		
		@FindBy(xpath="//button[contains(text(),'Login')]")
		WebElement submit;
		//button[contains(text(),'Login')]
			
		@FindBy(xpath="//a[@class='cc-btn cc-dismiss']")
		WebElement btnDismiss;
		
		@FindBy(xpath="//li[contains(text(),'The email or password provided is incorrect.')]")
		WebElement errorMessage;
		
		
		public void setLoginCredentials(HashMap<String,String> input)
		{
			email=input.get("email");
			password=input.get("password");
			
		}
		
		
		//public ProductCatalogue loginApplication(String email,String password)
		public ProductCatalogue loginApplication() throws Throwable
		{
			
			//try
			//{
				waitForElementToAppear(Acct);
				Acct.click();
			//}
			//catch(Exception Ex)
			//{
			//	Mob_Acct.click();
			//}
			
			//try
			//{
				//btnDismiss.click();
			//}
			//catch(Exception Ex)
			//{
				userEmail.sendKeys(email);
				passwordEle.sendKeys(password);
				submit.click();
			//}
			
			//waitForElementToDisappear();
			
			System.out.println("Application login");
		
			// DIFF 1. BELOW IS THE XPATH FOR MESSAGE COMING ON APMEX TESTSITE  - IN CASE OF PROD NOT COMING     
			try
			{
				driver.findElement(By.xpath("//div[@class='modal-content']//button[@class='close']")).click();
			}
			catch (Exception Ex)
			{
				ProductCatalogue productCatalogue = new ProductCatalogue(driver);
				return productCatalogue;
			}
			
			ProductCatalogue productCatalogue = new ProductCatalogue(driver);
			return productCatalogue;
		
			//productCatalogue.getProductByName("1");
			//return productCatalogue;	
			//MyAccount myAccount = new MyAccount(driver);
			//return myAccount;
			
		}	
					
		public void goTo()
		{
			
			//driver.get("https://apmex.com");
			driver.get("https://testsite.apmex.com/");	
		}
		
		public String getErrorMessage()
		{
			waitForElementToAppear(errorMessage);
			return errorMessage.getText();
		}
		
				
}

	




