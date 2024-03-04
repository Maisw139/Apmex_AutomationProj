

package SeleniumFrameWorkDesign.pageObjects;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import SeleniumFrameWorkDesign.AbstractComponents.AbstractComponents1;

public class PlaceOrderPage extends AbstractComponents1 
{
	WebDriver driver;
	public PlaceOrderPage(WebDriver driver)

	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath = "//a[contains(text(),'Proceed To Payment Method')] | //a[(normalize-space(text())='Proceed to Payment Method')]")
	WebElement BtnPayMethod;
		
	
	//@FindBy(xpath= "//a[contains(text(),'Proceed to Shipping Method')]")
	@FindBy(xpath= "//button[contains(text(),'Proceed to Shipping Method')]")
	WebElement BtnShipMethod;
		
	@FindBy(xpath="//a[contains(text(),' Review Your Order')]")
	WebElement BtnReviewOrder;
	
	@FindBy(id="card-holder-name-1")
	WebElement ccname;

	
	//@FindBy(id="card-number-1")
	@FindBy(id="credit-card-number")
	WebElement ccnumber;
	
	//@FindBy(id="braintree-hosted-field-expirationDate")
	@FindBy(id="expiration")
	WebElement cExpDate;
	
	@FindBy(id="cvv")
	//@FindBy(xpath="//div[@id='card-verification-code-1']")
	WebElement cvv;
	
	
	//@FindBy(xpath="//div[@class='card-select']//div[@class='card-select-card new-address']//address//p[contains(text(),' Add new card ")
	@FindBy(xpath="//div[@id='payment-cc-list']//p[1] | (//strong[normalize-space()='Add New Card'])")
	WebElement addNewCard;
	
	//@FindBy(xpath="//a[contains(text(),'Edit')]")
	@FindBy(xpath="//div[@class='header-action']//a[contains(text(),'Edit')] | //div[@id='shipTo']//*[name()='svg']")
	WebElement btnEdit;
	
	//@FindBy(xpath="//div[@class='span-7']//i[@class='not-disabled target-icon apmex-icons-circle-check']")
	//@FindBy(xpath="//div[@class='span-7']//i[contains(@class,'not-disabled target-icon apmex-icons-circle-check')]")
	// Below xpath is relevant when credit card checkbox is not clicked then we have to select it and  
	@FindBy(xpath="//div[@class='span-7']//i[contains(@class,'apmex-icons-circle-blank not-disabled target-icon')] | (//i[@class='apmex-icons-circle-blank not-disabled target-icon'])[1]")
	WebElement chkCC;
	
	@FindBy(id="braintree-hosted-field-number")
	WebElement iFrame;
	
	@FindBy(xpath="//iframe[@id='braintree-hosted-field-expirationDate']")
	WebElement iFrame1;
	
	@FindBy(xpath="//a[contains(text(),'Delete')]")
	WebElement btnDelete;
	
	
	// IN CASE OF PRODUCTION SITE
	/*
	public void AddCard()
	{
		
		System.out.println("Inside function - Add new Card");
		
		/* SCRIPT IN CASE TO DELETE THE CARD 
		//waitForElementToAppear(btnDelete);
	    //wait.until(ExpectedConditions.elementToBeClickable(btnDelete);
		//waitForElementToBeClickable(btnDelete);
		//btnDelete.click();
		//System.out.println("Delete prev card");
		//driver.findElement(By.xpath("//a[contains(text(),'Delete')]")).click();
		//waitForElementToAppear(addNewCard);
		*/
	/*	
		try
		{
		    addNewCard.click();
		}
		catch(Exception NoSuchElementException)
		{
			System.out.println("Add new card clicked");
			ccname.sendKeys("Anu_test Sharma");
			
		
		// IF TO LOCATE/SAVE  IFRAME BY LOCATOR AS WEBELEMENT  
		//By iframeLocator = By.XPath("//iframe[contains(@src,'assets.braintreegateway.com/hosted-fields')]");
		//IWebElement iframe = driver.FindElement(iframeLocator);
		//driver.SwitchTo().Frame(iframe);
		
		driver.switchTo().frame(iFrame);
		
		//ccnumber.sendKeys("4111 1111 1111 1111");
		ccnumber.sendKeys("4400 6677 2400 8309");

		//driver.switchTo().frame("braintree-hosted-field-expirationDate");
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame(iFrame1);
		//cExpDate.sendKeys("02/25");
		cExpDate.sendKeys("11/28");
		driver.switchTo().defaultContent();
		driver.switchTo().frame("braintree-hosted-field-cvv");
		//cvv.sendKeys("123");		
		cvv.sendKeys("050");
		
		
		driver.switchTo().defaultContent();
		driver.findElement(By.id("PaymentModel_SaveCreditCardInformation")).click();
		}
		//System.out.println("Exiting Add card function");
		
	}*/
	
	//IN CASE OF TESTSITE 
	
	public void AddCard()
	{
		
		System.out.println("Inside function - Add new Card");
		
		/* SCRIPT IN CASE TO DELETE THE CARD 
		//waitForElementToAppear(btnDelete);
	    //wait.until(ExpectedConditions.elementToBeClickable(btnDelete);
		//waitForElementToBeClickable(btnDelete);
		//btnDelete.click();
		//System.out.println("Delete prev card");
		//driver.findElement(By.xpath("//a[contains(text(),'Delete')]")).click();
		//waitForElementToAppear(addNewCard);
		*/
		
		// Using try catch construct as sometimes Addnew card  button is present and sometimes it is missing - when missing using catch block to handle tht exception
		
		try
		{
		    
			//addNewCard.click();
			moveTo(addNewCard);       // Added for mobile view  
			
		    
		    System.out.println("Add new card clicked from try");
		    
		    ccname.sendKeys("Anu_test Sharma");
			
		
		// IF TO LOCATE/SAVE  IFRAME BY LOCATOR AS WEBELEMENT  
		//By iframeLocator = By.XPath("//iframe[contains(@src,'assets.braintreegateway.com/hosted-fields')]");
		//IWebElement iframe = driver.FindElement(iframeLocator);
		//driver.SwitchTo().Frame(iframe);
		
		driver.switchTo().frame(iFrame);
		
		ccnumber.sendKeys("4111 1111 1111 1111");
		//driver.switchTo().frame("braintree-hosted-field-expirationDate");
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame(iFrame1);
		cExpDate.sendKeys("02/25");
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame("braintree-hosted-field-cvv");
		cvv.sendKeys("123");		
		
		driver.switchTo().defaultContent();
		driver.findElement(By.id("PaymentModel_SaveCreditCardInformation")).click();
		}
		catch(Exception NoSuchElementException)
		{
			System.out.println("Add new card clicked from catch ");
			
			//div[@class='span-7']//i[@class='not-disabled target-icon apmex-icons-circle-check']
			
			ccname.sendKeys("Anu_test Sharma");
			
		// IF TO LOCATE/SAVE  IFRAME BY LOCATOR AS WEBELEMENT  
		//By iframeLocator = By.XPath("//iframe[contains(@src,'assets.braintreegateway.com/hosted-fields')]");
		//IWebElement iframe = driver.FindElement(iframeLocator);
		//driver.SwitchTo().Frame(iframe);
		driver.switchTo().frame(iFrame);
		
		ccnumber.sendKeys("4111 1111 1111 1111");
		//driver.switchTo().frame("braintree-hosted-field-expirationDate");
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame(iFrame1);
		cExpDate.sendKeys("02/25");
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame("braintree-hosted-field-cvv");
		cvv.sendKeys("123");		
		
		driver.switchTo().defaultContent();
		driver.findElement(By.id("PaymentModel_SaveCreditCardInformation")).click();
		}
				
	}

		
	public void PlaceOrder() throws InterruptedException
	{	
		
		System.out.println("Inside function - Place Order page");
		
		// Using try catch construct as sometimes Edit button is present and sometimes it is missing - when missing using catch block to handle tht exception	
		try
		{
			btnEdit.click();
			BtnPayMethod.click();
		}
		catch(Exception NoSuchElementException)
		{
			//BtnPayMethod.click();
			moveTo(BtnPayMethod);          // Move to replaced for Mobile View 
		}
			
		System.out.println("BtnPayMehtod clicked ");
		try
		{
			System.out.println("To click credit card option ");
			chkCC.click();
			AddCard();
			
		}
		catch(Exception NoSuchElementException)
		{
			//chkCC.click();
			AddCard();
		}
		//btnEdit.click();	
			
		//btnEdit.click();
		System.out.println("Exiting Add card function");
		
		//waitForElementToAppear(BtnShipMethod);
		
		//BtnShipMethod.click();
		moveTo(BtnShipMethod);
		System.out.println("Btn Shipped Method clicked");
		
		//btnEdit.click();
		waitForElementToAppear(BtnReviewOrder);
		BtnReviewOrder.click();
		//--------------------------------------------------
		//BtnReviewOrder.getLocation();
		//BtnReviewOrder.getCssValue();
		//--------------------------------------------------
		System.out.println("Btn Review Order Method clicked");
	
	}     
}
