

package SeleniumFrameWorkDesign.pageObjects;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import SeleniumFrameWorkDesign.AbstractComponents.AbstractComponents1;

public class PlaceOrderPage_MobView extends AbstractComponents1 
{
	WebDriver driver;
	public PlaceOrderPage_MobView(WebDriver driver)

	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath = "//a[contains(text(),'Proceed To Payment Method')] | (//a[(normalize-space(text())='Proceed to Payment Method')])[1]")
	WebElement BtnPayMethod;
		
	
	//@FindBy(xpath= "//a[contains(text(),'Proceed to Shipping Method')]")
	@FindBy(xpath= "//button[contains(text(),'Proceed to Shipping Method')]")
	WebElement BtnShipMethod;
		
	@FindBy(xpath="//a[contains(text(),' Review Your Order')]")
	WebElement BtnReviewOrder;
	

    //Place Your Order
	@FindBy (xpath = "//a[(normalize-space(text())='Place Your Order')]")
	WebElement BtnPlaceOrder;
	
	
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
	
	@FindBy(xpath="//span[contains(text(),'Credit Card')]/preceding-sibling::i | //strong[contains(text(),'Credit Card')]/parent::span/preceding-sibling::i")
	WebElement cc_prop;
	//@FindBy(xpath="//div[@class='span-7']//i[@class='not-disabled target-icon apmex-icons-circle-check']")
	//@FindBy(xpath="//div[@class='span-7']//i[contains(@class,'not-disabled target-icon apmex-icons-circle-check')]")
	// Below xpath is relevant when credit card checkbox is not clicked then we have to select it and  
	//@FindBy(xpath="//div[@class='span-7']//i[contains(@class,'apmex-icons-circle-blank not-disabled target-icon')] | (//i[@class='apmex-icons-circle-blank not-disabled target-icon'])[1]")
	@FindBy(xpath="//div[@class='span-7']//i[contains(@class,'apmex-icons-circle-blank not-disabled target-icon')]")
	WebElement chkCC;
	
	@FindBy(id="braintree-hosted-field-number")
	WebElement iFrame;
	
	@FindBy(xpath="//iframe[@id='braintree-hosted-field-expirationDate']")
	WebElement iFrame1;
	
	@FindBy(xpath="//a[contains(text(),'Delete')]")
	WebElement btnDelete;
	
	@FindBy(xpath="//div[@class='card-select']//a[contains(text(),'Delete')] | //div[@class='card-select']//*[@class='trash-icon']")
	List<WebElement> btnDelAddr;
	
	@FindBy(xpath="//p[contains(text(),'Add Address')] | //strong[contains(text(),'Add New Address')]  ")
	WebElement addNewAddr;
	
	//@FindBy(id="first_name")
	@FindBy(id="FirstName")
	WebElement frstName;
	
	//@FindBy(id="last_name")
	@FindBy(id="LastName")
	WebElement lstName;
	
	//@FindBy(id="add1")
	@FindBy(id="Add1")
	WebElement addr;
	
	@FindBy(id="Add2")
	WebElement apt;
	
	//@FindBy(id="country")
	@FindBy(id="Country")
	WebElement ctry;
	
	//@FindBy(id="state")
	@FindBy(id="State")
	WebElement st;
	
	//@FindBy(id="zip")
	@FindBy(id="Zip")
	WebElement zipcode;
	
	//@FindBy(id="primary_phone")
	@FindBy(id="PrimaryPhone")
	WebElement mob;
	
	//@FindBy(id="city")
	@FindBy(id="City")
	WebElement cty;
	
	//Use this Address
	@FindBy(xpath="//button[contains(text(),'Use this Address')]")
	WebElement useAddr;
	
	@FindBy(xpath="//button[contains(text(),'Save Address')]")
	WebElement saveAddr;
	
	private String firstName , lastName , Addr,Apt,Ctry,State,city,mobile,Zipcode ;
	private String cc_name,cc_number,cc_ExpDate,CVV; 
	
	
	public void setAddrDetails(HashMap<String,String>input)
	{
		//"firstName": "Anu",
		this.firstName=input.get("firstName");
		//"lastName": "Sharma",
		this.lastName=input.get("lastName");
		//"Addr":"5300 W Memorial Rd",
		this.Addr=input.get("Addr");
		//"Apt":"13M",
		this.Apt=input.get("Apt");
		//"Ctry":"US",
		this.Ctry=input.get("Ctry");
		//"State":"OK",
		this.State=input.get("State");
		//"city":"okc", 
	    this.city=input.get("city");
		//"mobile": "1234567890",
	    this.mobile=input.get("mobile");
	    this.Zipcode=input.get("zipcode");
	}
	
	public void setCCDetails(HashMap<String,String>input)
	{
		//"cc_name": "Anu",
		this.cc_name=input.get("cc_name");
	    //"cc_number":"4111 1111 1111 1111",
		this.cc_number=input.get("cc_number");		
	    //"cc_ExpDate":"02/25",
		this.cc_ExpDate=input.get("cc_ExpDate");
	    //"CVV":"321",
		this.CVV=input.get("CVV");
	}
	
	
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
		//driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL, Keys.UP);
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
			//moveTo(addNewCard);       // Added for mobile view  
			
		    
		    System.out.println("Add new card clicked from try");
		    ccname.clear();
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
		//Thread.sleep(500);
		}
				
	}
	


public void Payment_AddCard() throws InterruptedException
{
	System.out.println("Inside function - Payment_AddCard");
	
	// Using try catch construct as sometimes Edit button is present and sometimes it is missing - when missing using catch block to handle tht exception	
	/* THIS CODE IS ADDED NOW IN ITS OWN FN ShippingTo_AddAddress
	try
	{
		btnEdit.click();
		//BtnPayMethod.click();
		Thread.sleep(500);
		moveTo(BtnPayMethod);           // Move to replaced for Mobile View 
	}
	catch(Exception NoSuchElementException)
	{
		//BtnPayMethod.click();
		moveTo(BtnPayMethod);          // Move to replaced for Mobile View 
	}
		
	
	System.out.println("BtnPayMehtod clicked ");
	*/
	
	//String ccption_rdbtn=driver.findElement(By.xpath("//span[contains(text(),'Credit Card')]/preceding-sibling::i")).getAttribute("class");
	String ccption_rdbtn = cc_prop.getAttribute("class"); 
	System.out.println(ccption_rdbtn);
	
	//String ccption_rdbtn1=driver.findElement(By.xpath("//a[contains(text(),'Credit Card')]/parent::div//i")).getAttribute("class");
	//System.out.println(ccption_rdbtn1);
	//if(ccption_rdbtn.equalsIgnoreCase("not-disabled target-icon apmex-icons-circle-blank"))
	//if(ccption_rdbtn.contains("not-disabled target-icon apmex-icons-circle-blank"))
	if(ccption_rdbtn.contentEquals("apmex-icons-circle-blank not-disabled target-icon"))
	{
		System.out.println("Going to click radit btn credit card");
		//To scroll up the screen 
		driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL, Keys.UP);
		Thread.sleep(500);
		chkCC.click();
	}
	try
	
	{
		System.out.println("To click credit card option ");
		//chkCC.click();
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
	try
	{
		BtnShipMethod.click();
	}
	catch(Exception Ex)
	{
		moveTo(BtnShipMethod);
	}
	System.out.println("Btn Shipped Method clicked");
	
}


public void  Shipping_Mthd() throws InterruptedException 
{
	//btnEdit.click();
	//waitForElementToAppear(BtnReviewOrder);
	//BtnReviewOrder.click();
	try
	{
		BtnReviewOrder.click();
	}
	catch(Exception Ex)
	{
		moveTo(BtnReviewOrder);
	}
	
	
	
	//--------------------------------------------------
	//BtnReviewOrder.getLocation();
	//BtnReviewOrder.getCssValue();
	//--------------------------------------------------
	System.out.println("Btn Review Order Method clicked");

	
}

public void DeleteAddress() throws InterruptedException 
{
	System.out.println("Inside Function Delete Address");
	System.out.println("Size of DeleteAddr "+btnDelAddr.size());
    int Addr_count=btnDelAddr.size();
	// YET TO BE CORRECTED AS IT ONLY DELETES 2 ADDR AT TIME DONT KNOW WHY ?? 
	for (int i=0;i<Addr_count-1;i++)
	{
		System.out.println("Deleting "+i+" th address");
		btnDelAddr.get(i).click();
		driver.switchTo().alert().accept();
		driver.switchTo().defaultContent();
		Thread.sleep(5000);
	}
}

public void AddAddress() throws InterruptedException
{
	
	System.out.println("Inside function - Add Address");
	frstName.sendKeys("Anu");
	lstName.sendKeys("Sharma");
	addr.sendKeys("5300 W Memorial Road");
	//addr.sendKeys(Keys.TAB);
	//addr.sendKeys(Keys.TAB);
	driver.findElement(By.xpath("//a[contains(text(),'Address not recognized')]")).click();
	//apt.click();
	apt.sendKeys("13M");
	cty.sendKeys("okc");
	
	Thread.sleep(1000);
	//waitForElementToAppear(st);
	//waitForElementToBeClickable(st);
	
	
	
		selOpt(st,"OK");
		
		zipcode.sendKeys("73142");
		
		//Thread.sleep(1000);
		driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL, Keys.END);
		
		selOpt(ctry,"USA");
		Thread.sleep(1000);
		
		mob.sendKeys("1234567890");
		
		try
		{
			saveAddr.click();
		}
		catch(Exception Ex)
		{
			// In case addr not being saved and want to cancel 
			driver.findElement(By.id("addressFormSubmitBtn")).click();
		}
		
		//waitForElementToAppear(useAddr);
		
		//try
		//{
			//useAddr.click();
		//	if(BtnPayMethod.isDisplayed())
		//		return;
			
		//}
		//catch(Exception Ex)
		//{
		//	useAddr.click();
		//	System.out.println("Use Addr not there");
		//}
		//if(useAddr.isDisplayed())
		//	useAddr.click();
		
	
	
	
}


public void ShippingTo_AddAddress() throws InterruptedException
{
	
	int count =0;
	int exe=0;
	int maxtries=3;
	int delt=0;
	while(true)
	{
		try
		{
			
			//if(addNewAddr.isDisplayed())
			// **********  THIS TRY IS FOR THE CASE OF BTN EDIT PRESENCE  
			try
			{
				//System.out.println("Button edit - true"+btnEdit.isDisplayed());
				//moveTo(addNewAddr);

				//Below edit is commented as there cud be multiple and already pane of Add address is expanded
				
				String shiptoPanel =driver.findElement(By.xpath("(//div[@id='shipTo']//div)[1]")).getAttribute("class");
				System.out.println(shiptoPanel);
				
				if (shiptoPanel.contains("panel-header panel-header-complete"))
						btnEdit.click();
				
				if (delt==0)
				{
					System.out.println("Trying to delete existing addresses if any");
					DeleteAddress();
					delt=1;
				}
				
				System.out.println("Calling add new address from try");
				waitForElementToAppear(addNewAddr);
				moveTo(addNewAddr);
				AddAddress();
				//System.out.println("Button edit - true"+btnEdit.isDisplayed());
			}
			// ********* This CATCH IS FOR IF NO  ADDRESS IS PRESENT AT ALL 
			catch(Exception NoSuchElementException)
			{
				//btnEdit.click();
				System.out.println("Calling add new address from catch");
				//moveTo(addNewAddr);
				// THIS TRY IS FOR THE CASE WHEN ADD NEW ADDRESS BUTTON IS PRESENT 
				try
				{
					moveTo(addNewAddr);
					AddAddress();
				}
				// THIS IS FOR THE CASE WHEN FIRST TIME ADDRESS BEING ADDED 
				catch(Exception NoSuchElementException1)	
				{
					AddAddress();
				}
			}	
			//addNewAddr.click();
			//AddAddress();
			System.out.println("Exit Add Address");
			
			// ***************    BELOW PART IS APPLICABLE WHEN NOT ADDING NEW ADDRESS***********************// 
			
			//waitForElementToBeClickable(BtnPayMethod);
			//BtnPayMethod.click();
			
			//waitForElementToAppear(BtnPayMethod);
			
			// ******* TO WATCH FOR BUTTON PAYMENT METHOD AND PROCEED 
			try
			{
				System.out.println("To click Proceed to Payment button");
				moveTo(BtnPayMethod);
			}
			
			catch(Exception e)
			{
				//e.printStackTrace();
				exe=1;
			}
			//waitForElementToAppear(BtnPayMethod);
			// SUCCESS WITH ADDING ADDRESS 
			exe=1;
			
			
		}
		
		// **********  TO BREAK THROUGH OUTER WHILE LOOP WHEN MAX TRIES REACHES 3
		catch(Exception NoSuchElementException)
		{
		/* ALTERNATIVE TRIED 1 
		moveTo(addNewAddr);
		addNewAddr.click();
		AddAddress();
		System.out.println("Exit Add Address");
		waitForElementToBeClickable(BtnPayMethod);
		BtnPayMethod.click();
		moveTo(BtnPayMethod);
		System.out.println("BtnPayMehtod clicked ");
		*/

//*********************************************************

			if(count==maxtries)
			{
				System.out.println("Tried 3 times ");
				NoSuchElementException.printStackTrace();
			}
			count++;
		
		}
		
		if(exe==1)
		{
			System.out.println("Print count "+count);
				return;
		}
	}
	
}


public OrderInfoPage PlaceOrder() throws InterruptedException
{	
	
	System.out.println("Inside function - Place Order page");
	
	// Using try catch construct as sometimes Edit button is present and sometimes it is missing - when missing using catch block to handle tht exception	
	//waitForElementToBeClickable(BtnPayMethod);
	//BtnPayMethod.click();
	
	// Function created to move to element as continuously unable to locate element exception was there 
	
	//waitForElementToBeClickable(BtnPayMethod);
	//BtnPayMethod.click();
			
	ShippingTo_AddAddress();
	
	// Block to execute if credit card option is not selected 
	
	Payment_AddCard();
	
	
	//btnEdit.click();
	//waitForElementToBeClickable(BtnReviewOrder);
	//waitForElementToAppear(BtnReviewOrder);
	//BtnReviewOrder.click();
	Shipping_Mthd();
	//--------------------------------------------------
	//BtnReviewOrder.getLocation();
	//BtnReviewOrder.getCssValue();
	//--------------------------------------------------
	System.out.println("Btn Review Order Method clicked");
	
	try
	{
		System.out.println("Inside try clicking button place order");
		
		moveTo(BtnPlaceOrder);
	}
	catch(InterruptedException e)
	{
		System.out.println("Inside catch try clicking button place order");
		
		BtnPlaceOrder.click();
		//moveTo(BtnReviewOrder);
		e.printStackTrace();
	}
	
	
	
	return new OrderInfoPage(driver);

}     
}



//***************************************************************************************
/*  OLD VERSION OF PLACE ORDER
 //*****************************************************************************

		
	public void PlaceOrder() throws InterruptedException
	{	
		
		System.out.println("Inside function - Place Order page");
		
		// Using try catch construct as sometimes Edit button is present and sometimes it is missing - when missing using catch block to handle tht exception	
		try
		{
			btnEdit.click();
			//BtnPayMethod.click();
			Thread.sleep(500);
			moveTo(BtnPayMethod);           // Move to replaced for Mobile View 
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
		try
		{
			BtnShipMethod.click();
		}
		catch(Exception Ex)
		{
			moveTo(BtnShipMethod);
		}
		System.out.println("Btn Shipped Method clicked");
		
		//btnEdit.click();
		//waitForElementToAppear(BtnReviewOrder);
		//BtnReviewOrder.click();
		moveTo(BtnReviewOrder);
		//--------------------------------------------------
		//BtnReviewOrder.getLocation();
		//BtnReviewOrder.getCssValue();
		//--------------------------------------------------
		System.out.println("Btn Review Order Method clicked");
	
	}     
}
*/
 

//******************************************************************************************
/*
 * COPIED FROM BULLION WEBSITE
public void Payment_AddCard()
{
	try
	{
		System.out.println("To click credit card option ");
		chkCC.click();
		
	}
	catch(Exception NoSuchElementException)
	{
		waitForElementToBeClickable(chkCC);
		chkCC.click();
	}
	//btnEdit.click();	
	
	AddCard();	
	//btnEdit.click();
	
	System.out.println("Exiting Add card function");
	
	//waitForElementToBeClickable(BtnShipMethod);
	//waitForElementToAppear(BtnShipMethod);
	//BtnShipMethod.click();
	try 
	{
		moveTo(BtnShipMethod);
	} 
	catch (InterruptedException e) 
	{
		// TODO Auto-generated catch block
		
		e.printStackTrace();
	}
	
	System.out.println("Btn Shipped Method clicked");
}


public void  Shipping_Mthd() 
{
	try 
	{
		System.out.println("Inside try clicking button review order");
		
		moveTo(BtnReviewOrder);
	} 
	catch (InterruptedException e) 
	{
		// TODO Auto-generated catch block
		System.out.println("Inside catch try clicking button review order");
		
		BtnReviewOrder.click();
		//moveTo(BtnReviewOrder);
		e.printStackTrace();
	}
}

	
public void PlaceOrder() throws InterruptedException
{	
	
	System.out.println("Inside function - Place Order page");
	
	// Using try catch construct as sometimes Edit button is present and sometimes it is missing - when missing using catch block to handle tht exception	
	//waitForElementToBeClickable(BtnPayMethod);
	//BtnPayMethod.click();
	
	// Function created to move to element as continuously unable to locate element exception was there 
	
	//waitForElementToBeClickable(BtnPayMethod);
	//BtnPayMethod.click();
			
	ShippingTo_AddAddress();
	// Block to execute if credit card option is not selected 
	Payment_AddCard();
	
	
	//btnEdit.click();
	//waitForElementToBeClickable(BtnReviewOrder);
	//waitForElementToAppear(BtnReviewOrder);
	//BtnReviewOrder.click();
	Shipping_Mthd();
	//--------------------------------------------------
	//BtnReviewOrder.getLocation();
	//BtnReviewOrder.getCssValue();
	//--------------------------------------------------
	System.out.println("Btn Review Order Method clicked");

}     
}


*/
