
package SeleniumFrameWorkDesign.pageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFrameWorkDesign.AbstractComponents.AbstractComponents1;

//import rahulshettacademy1.pageobjects.WebDriver;

public class CheckOutPage1 extends AbstractComponents1
{

	//driver.findElement(By.xpath("//a[contains(text(),'Begin Checkout')]")).click();
	WebDriver driver;
	
	@FindBy(xpath="//a[contains(text(),'Begin Checkout')]")
	WebElement BtnChkOut;
	
	@FindBy(xpath="//a[contains(text(),'Proceed To Checkout')] | (//a[contains(text(),'Proceed to Checkout')])[1]")      // Pipe symbol added for mobile view 
	WebElement BtnPrcdChkOut;
	
	@FindBy(xpath="//a[contains(text(),'Accept New Pricing')]")
	WebElement BtnAccptNewPrice; 
	
	public CheckOutPage1(WebDriver driver)

	{	
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}

	//public PlaceOrderPage gotoPlaceOrdePage() throws InterruptedException
	public PlaceOrderPage_MobView gotoPlaceOrdePage() throws InterruptedException
	{
		
		BtnChkOut.click();
		Thread.sleep(500);        // Added for mobile view 
		
		//waitForElementToAppear(BtnPrcdChkOut);
		BtnPrcdChkOut.click();
		PlaceOrderPage_MobView po= new PlaceOrderPage_MobView(driver);
		/*
		try
		{
			BtnAccptNewPrice.click();
			PlaceOrderPage po= new PlaceOrderPage(driver);
			return po;
		}
		catch(Exception NoSuchElementException)
		{
			PlaceOrderPage po= new PlaceOrderPage(driver);
			return po;
		}
		*/
		return po;
	}
	
	
}
