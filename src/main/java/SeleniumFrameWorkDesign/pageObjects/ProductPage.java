


// CLASS TO REPRESENT THE PRODUCT PAGE DETAILS AND POSSIBLE OPERATIONS  

package SeleniumFrameWorkDesign.pageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import SeleniumFrameWorkDesign.AbstractComponents.AbstractComponents1;

public class ProductPage extends AbstractComponents1{

	
		WebDriver driver;
		
		
		public ProductPage(WebDriver driver)
		{	
			super(driver);
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(id="q")
		WebElement srchTxtBox;              
		
		//@FindBy(id="q-search-submit")
		@FindBy(xpath="//button[@class='form-search-button']")
		WebElement srchSubmit;
		
		@FindBy(xpath="//div[@class='product-information-bg']//h5[@class='mb-0 me-1']")
		WebElement singlePrice;		
		
		@FindBy(xpath="//div[@class='product-information-bg']//h1[@itemprop='name']")
		WebElement prodName;
	    
		@FindBy(xpath="//div[@class='hstack gap-0 align-items-center align-self-center input-qty-box']//button[@class='btn btn-link btn-minus p-0 mb-0 border-0']")
		WebElement btnDec;
		
		//@FindBy(xpath="//div[@class='hstack gap-0 align-items-center align-self-center input-qty-box']//button[@class='btn btn-link btn-plus p-0 mb-0 border-0']")
		//@FindBy(xpath="(//div[@class='hstack gap-0 align-items-center align-self-center input-qty-box']//button[@class='btn btn-link btn-plus p-0 mb-0 border-0']//i[@class='bi bi-plus fs-5 fa-fw'])[1]")
		// The above was index xpath and below is the relative xpath which solved the problem of every time changing index  
		@FindBy(xpath="//div[@class='d-flex justify-content-between align-items-center gap-2']//i[@class='bi bi-plus fs-5 fa-fw']")
		WebElement btnInc;
		
		
		//@FindBy(xpath="//div[@class='hstack gap-0 align-items-center align-self-center input-qty-box']//input[@class='btn btn-lg mb-0']")
		@FindBy(xpath="//input[@class='btn btn-lg mb-0']")
		WebElement orderQty;
		
		@FindBy(xpath="//div[@class='d-flex justify-content-between align-items-center gap-2']//button[contains(normalize-space(text()),'Add To Cart')]")
		WebElement ATC;
		
		@FindBy(xpath="//div[@aria-label='cookieconsent']")
		WebElement mssgCookieConsent;
		
		
		//public WebElement getProductByName(String productname)
		public void getProductByName(String productname) 
		{
			
		}
		public String getProductTitle()
		{
			
			return  prodName.getText();
		}
		
		public String getProductPrice()
		{
			return singlePrice.getText();
		}
		
		
		public String getProductQty()
		{
			String qty;
			qty=orderQty.getAttribute("Value");
			return qty;
		}
		
		// HERE WILL REQUIRE THE INPUT QTY TO CREATE NUMBER OF ITEMS REQUIRED TO ORDER 
		public String setProductQty() throws InterruptedException
		{
			int ordQty; //= 5;
			int i=0;
			String qty;
			
			ordQty= Integer.parseInt(getProductQty());
			
			System.out.println("Qty on product is "+ ordQty);
			System.out.println("Order product Qty - On productPage");
			
			 
			//Thread.sleep(500);
			//waitForElementToAppear(btnInc);
			try
			{
				while(ordQty!=3)
				{
					//btnInc.click();
					moveTo(btnInc);
					System.out.println("Clicked");
					ordQty++;
				}
			}
			catch(Exception Ex)
			{
				
				
				String attrib=mssgCookieConsent.getAttribute("class");
				if (!(attrib.contains("cc-invisible")))
					driver.findElement(By.xpath("//div[@role='dialog']//div[@class='cc-compliance']//a")).click();
									
				
				while(ordQty!=5)
				{
					//btnInc.click();
					moveTo(btnInc);
					System.out.println("Clicked");
					ordQty++;
				}
			}
			
			qty= orderQty.getAttribute("Value");
			
			//System.out.println("No of items after  "+ Integer.parseInt(orderQty.getText()));
			return qty;
				
		}

// THIS NEEDS T CHECK AS ON APMEX THERE IS NO CART SUMMARY PAGE 
/*
		public CartSummary addToCart() throws InterruptedException
		{
			moveTo(ATC);
			waitForAjaxControls(20);
			CartSummary cs= new CartSummary(driver);
			return cs;
			//ATC.click();
		}
*/
}
