package SeleniumFrameWorkDesign.pageObjects;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFrameWorkDesign.AbstractComponents.AbstractComponents1;
import SeleniumFrameWorkDesign.resources.GlobalFunc;

public class OrderInfoPage extends AbstractComponents1{

	WebDriver driver;
	public OrderInfoPage(WebDriver driver)
	{
			super(driver);
			this.driver=driver;
			PageFactory.initElements(driver, this);
	}	

	@FindBy(xpath="//div[@id='modal-showReviewPopup']//button[@class='close']")
	WebElement showReviewPopup;
	
	
	//@FindBy(xpath="//span[contains(text(),'Your Order Has Been Submitted')]")
	@FindBy(xpath="//div[@class='checkout-layout']//header[@class='confermation-splash']//h2")
	WebElement msgOrderSubmit;	
	
	@FindBy(xpath="//img[@id='sa_close']")
	WebElement feedbackPopup;
	
	@FindBy(xpath="//span[@class='fw-semibold fs-5 text-black']")
	WebElement orderID;
	
	@FindBy(xpath="//span[contains(text(),'Order Date')]/following-sibling::span")
	WebElement orderDate;
	
	@FindBy(xpath="//span[contains(text(),'Status')]/following-sibling::span")
	WebElement status;
	
	@FindBy(xpath="//span[contains(text(),'Payment Method')]/following-sibling::span")
	WebElement pymtMethod;
	
	@FindBy(xpath="//span[contains(text(),'Ship To Address')]/following-sibling::span")
	WebElement shipToAddr;
	
	@FindBy(xpath="//table[@class='mt-1 _list_order_attdw_7 table']")
	WebElement orderSummary;
	
	@FindBy(xpath="//span[contains(text(),'Subtotal')]/following-sibling::span")
	WebElement subTotal;
	
	@FindBy(xpath="//span[contains(text(),'Shipping & Insurance')]/following-sibling::span")
	WebElement shipInsurance;
	
	@FindBy(xpath="//span[contains(text(),'Total:')]/following-sibling::span")
	WebElement total;
	
	
	public void closeOrderTrackingPopup() throws InterruptedException
	{
		moveTo(showReviewPopup);
	}
	
	
	public void closeFeedbackPopup() throws InterruptedException
	{
		//feedbackPopup.click();
		moveTo(feedbackPopup);
		
	}
	
	public String mssgSubmit()
	{
		return msgOrderSubmit.getText();
	}
	
	
	
	
	public String getorderID()
	{
		return orderID.getText();
	}
	
	public String getorderDate()
	{
		return orderDate.getText();
	}
	
	public String getorderStatus()
	{
		return status.getText();
	}
	
	public String getpymtMethod()
	{
		return pymtMethod.getText();
	}
	
	public String getshipToAddr()
	{
		return shipToAddr.getText();
	}
	
	public String getsubTotal()
	{
		return subTotal.getText();
	}
	
	public String getshipInsurance()
	{
		return shipInsurance.getText();
	}
	
	public String getTotal()
	{
		return total.getText();
	}
	
	// Read all the quantities
	// Get the qty in hashmap objecte and return to test
	
	public HashMap<String,Object> getOrderSummary()
	{
		
		int rows = orderSummary.findElements(By.xpath("//tr")).size();
		GlobalFunc GF = new GlobalFunc();
		
		String item , item_Price , Qty , Total;
		HashMap<String,Object> orderSummry = new HashMap<String,Object>();
		
		System.out.println("No of rows" + rows);
		
		for (int i =1;i<=rows-2;i++ )
		{
			
			int cols = orderSummary.findElements(By.xpath("//tr[" + i + "]")).size();
			System.out.println("No of cols"+cols);
			//JavascriptExecutor js= (JavascriptExecutor)driver;
			int j=1;
			//for (int j=1;j<=;j++)
			//{
				//table[@class='mt-1 _list_order_attdw_7 table']//tr[1]//td[3]
			
			
				item = orderSummary.findElement(By.xpath("//tr[" + i + "]//td[" + j +"]")).getText();
				System.out.println("Item is"+item);
				orderSummry.put("item", item);
				
				item_Price = orderSummary.findElement(By.xpath("//tr[" + i + "]//td[" + (j+1) +"]")).getText();
				double i_P= GF.numbValue(item_Price);
				System.out.println("Item Price is "+i_P);
				
				orderSummry.put("item_Price",i_P );
				
				Qty = orderSummary.findElement(By.xpath("//tr[" + i + "]//td[" + (j+2) +"]")).getText();
				int qty= Integer.parseInt(Qty);
				
				System.out.println("Quantity is "+qty);
				
				orderSummry.put("Quantity",qty );
				
				Total=orderSummary.findElement(By.xpath("//tr[" + i + "]//td[" + (j+3) +"]")).getText();
				double total=GF.numbValue(Total);
				System.out.println("Total is "+total);
				
				orderSummry.put("Total",total );
			//}
		}
		
		
		return orderSummry;
		
	}
		
}
