



package SeleniumFrameWorkDesign.pageObjects;
//package rahulshettacademy1.pageobjects;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFrameWorkDesign.AbstractComponents.AbstractComponents1;

//import rahulshettyacademy1.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponents1
{

	WebDriver driver;
	
	
	public ProductCatalogue(WebDriver driver)
	{
		
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="q")
	WebElement srchTxtBox;              
	
	@FindBy(id="q-search-submit")
	WebElement srchSubmit;
	
    
	//public WebElement getProductByName(String productname)
	public CheckOutPage1 getProductByName(String productname) throws InterruptedException 
	{
		
		//waitForElementToDisappear();
		
		srchTxtBox.sendKeys(productname);
		srchSubmit.click();
		
		//String str = "'pdt-";
		String str="'";
		str=str.concat(productname+"'");
		System.out.println(str);
		
		
		// IN TEST ENV ADD TO CART BUTTON IS ONLY INSIDE MAIN FORM 
		Thread.sleep(5000);                             // Added for Mobile View 
		
		//WebElement prod1 = driver.findElement(By.xpath("//div[@class='search-main']//div[@id="+str+"]//i[@class='add-to-cart-button'] | //div[@class='search-main']//div[@id="+str+"]//*[contains(text(),'Add to Cart')]"));
		//WebElement prod1 = driver.findElement(By.xpath("//div[@class='search-main']//div[@id="+str+"]//i[@class='add-to-cart-button'] | //div[@class='search-main']//div[@id="+str+"]//a[@title='1 oz American Gold Eagle Coin BU (Rand...']"));
		//WebElement prod1 = driver.findElement(By.xpath("//div[@class='search-main']//div[@id="+str+"]//a[@title='1 oz American Gold Eagle Coin BU (Rand...']"));
		
		//WebElement prod1= driver.findElement(By.xpath("//div[@class='search-main']//div[@id="+str+"]//i[@class='add-to-cart-button'] | //div[@class='search-main']//div[@id="+str+"]//div[@class='vwoAddToCart']"));//
		WebElement prod1= driver.findElement(By.xpath("//a[@title="+str+"]//i[@class='add-to-cart-button'] | //div[@class='search-main']//div[@id="+str+"]//div[@class='vwoAddToCart']"));
		//waitForElementToAppear(prod1);
		//try
		//{
			moveTo(prod1);
			//prod1.click();

			
		//}
		//catch(Exception Ex)
		//{
		//	moveTo(prod1);
		//}
		
		//prod1.click();
		
		// DIFF2 -  PROD ENV 
		//driver.findElement(By.xpath("//button[contains(text(),' Add To Cart')]")).click();
		System.out.println("Product Added");
		
		CheckOutPage1 chkoutPage= new CheckOutPage1(driver);
		
		return chkoutPage;
		
		//return prod1;
		
		//Example to show how to add string variables in xpath 

		////book[author="+var1+"]/year')  -- 		
		////div[@class='search-main']//div[@id='pdt-1']
		
		////div[@class='search-main']//div[@id='pdt-1']//i[@class='add-to-cart-button']
				
	/*	TO SHOW EXAMPLE OF USING STREAMS 	
		products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);*/
		//return prod1;
	}
	
	
	//Function to apply the search filters  OR
	//Function to get the page urls either thru excel 
	public void ApplyFilters()
	{
		//driver.navigate().to("https://testsite.apmex.com/category/25260/1-oz-silver-rounds?page=2");
		//driver.navigate().to("https://testsite.apmex.com/category/23121/canadian-silver-maple-leaf-coins");
		//driver.navigate().to("https://testsite.apmex.com/category/11020/1-oz-american-gold-eagle-coins");
		driver.navigate().to("https://testsite.apmex.com/category/25625/1-oz-silver-bars");
	}
	
	
	
	//  Function to get the all the products in search page (Category or PLP) and to get know how
	public void getProducts()
	{
		
		
		//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']
		
		//To get the product title link
		
		List <WebElement> srch_prd=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a"));
		
		//To get the product price to set the availability class-price/price discounted  
		//List<WebElement> srch_prd_price= driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='pt-1']//span[@class='price']"));
        List<WebElement> srch_prd_price=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a/ancestor::div[@class='product-item-title px-2 my-2']/following-sibling::div[@class='pt-1']//span[@class='price'] |"
		+ "//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a/ancestor::div[@class='product-item-title px-2 my-2']/following-sibling::div[@class='pt-1']//span[@class='price discounted']"));

		int srch_size = srch_prd.size();
		String price;
		int prdct_avlbl=1;
		
		System.out.println(srch_size);
	
		String[] hrefval;
		
		String prodref,prodID;
		
		WebElement btnATC;
		
		for (int i=0;i<srch_size;i++)
		{
			
			    //Get the product id from product title link
				
			    prdct_avlbl=1;
				System.out.println(srch_prd.get(i).getAttribute("data-eventlabel"));
				
				prodref=srch_prd.get(i).getAttribute("data-eventlabel");
				
				// SPLIT FUNCTION DOES NOT WORK WITH PIPE SYMBOL DON'T KNOW ABT OTHER EXCEPTIONS
				
				prodref=prodref.replace("|", ":");
				hrefval= prodref.split(":");
				
				//System.out.println("array is"+hrefval);
				
				//int s= hrefval[1].length;
				
				prodID = hrefval[1];
				System.out.println("Prd ID is "+prodID);
			    
				price= srch_prd_price.get(i).getText();
				System.out.println("Price is "+price);
				
				//driver.manage().window().getSize().
				//driver.findElement(By.xpath("//div[[@class='container search-results products-group']")).getCssValue();
				// Get the indicator of product is avlbl or not 
				if(price.equals(""))
				{
					prdct_avlbl=0;
					
					
				}
				//else
				//{
				System.out.println("PrdctAvlbl is "+prdct_avlbl);
					String PID="'";
					//PID.concat("'");
					//PID.concat(prodID);
					//PID.concat("'");
					PID=PID+prodID;
					PID=PID+"'";
					
					System.out.println("PID is"+ PID);
					
					btnATC = driver.findElement(By.xpath("//a[contains(@onclick,"+PID+")]"));
					System.out.println(btnATC);
				//}
				
				
				System.out.println("Location x is"+btnATC.getLocation().x);
				System.out.println("Location y is"+btnATC.getLocation().y);
				System.out.println("Ht is"+btnATC.getSize().height);
				System.out.println("Wd is"+btnATC.getSize().width);
				
				// Get the button details of product on page to compare
				
				
		}
		
		
		}
		
		public void compareProd() throws InterruptedException
		{
	
			
			List <WebElement> srch_prd=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a"));
			
			 int oos_ct=0;
			
			//To get the product price to set the availability class-price/price discounted  
			//List<WebElement> srch_prd_price= driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='pt-1']//span[@class='price']"));
	List<WebElement> srch_prd_price=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a/ancestor::div[@class='product-item-title px-2 my-2']/following-sibling::div[@class='pt-1']//span[@class='price'] |"
			+ "//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a/ancestor::div[@class='product-item-title px-2 my-2']/following-sibling::div[@class='pt-1']//span[@class='price discounted']"));

			//TO get the products avlbl in search 
			List<WebElement>prdct_avlbl=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']"));
	
			List<WebElement> OOS_prod1=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='prodoct-availability mb-2 mx-1']//span[@class='d-block pt-3 '] | //div[@class='prodoct-availability mb-2 mx-1']//a[@class='btn btn-blue btn-block alert-me-btn']//span"));
			int srch_size = srch_prd.size();
			String l_price,r_price;
			int l_prdct_avlbl=1;
			int r_prdct_avlbl=1;
			
			System.out.println(srch_size);
		
			String[] l_hrefval , r_hrefval;
			
			String l_prodref,r_prodref,l_prodID,r_prodID;
			
			WebElement btnATC_Left , btnATC_Right;
			
			int j=0 ,max_i=0;
			
			if (srch_size%2==0)
				max_i=srch_size-2;
			else
				max_i=srch_size-3;
			
			for (int i=0 ;i<=max_i;i=i+2)
			{
					j=i+1;
					
					if(j==srch_size-1)
						break;
					
					l_prdct_avlbl=1;
					r_prdct_avlbl=1;
					
					System.out.println(srch_prd.get(i).getAttribute("data-eventlabel"));
					l_prodref=srch_prd.get(i).getAttribute("data-eventlabel");
					l_prodref=l_prodref.replace("|", ":");
					l_hrefval= l_prodref.split(":");
					
					
					System.out.println(srch_prd.get(j).getAttribute("data-eventlabel"));
					r_prodref=srch_prd.get(j).getAttribute("data-eventlabel");
					r_prodref=r_prodref.replace("|", ":");
					r_hrefval= r_prodref.split(":");
					
					
					//System.out.println("array is"+hrefval);
					
					//int s= hrefval[1].length;
					
					l_prodID = l_hrefval[1];
					System.out.println("Prd ID is "+l_prodID);
				    
					r_prodID = r_hrefval[1];
					System.out.println("Prd ID is "+r_prodID);
				    
					
					l_price= srch_prd_price.get(i).getText();
					System.out.println("Price is "+l_price);
					
					r_price= srch_prd_price.get(j).getText();
					System.out.println("Price is "+r_price);
					
					//driver.manage().window().getSize().
					//driver.findElement(By.xpath("//div[[@class='container search-results products-group']")).getCssValue();
					// Get the indicator of product is avlbl or not 
					
					if(l_price.equals(""))
					{
						
						l_prdct_avlbl=0;
						
						//div[@class='prodoct-availability mb-2 mx-1']//span
						//div[@class='product-item-title px-2 my-2']
						WebElement OOS_prod=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a")).get(i);
						//WebElement OOS_prod1=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']")).get(l_oos_ct);
						
						
						System.out.println("For product ------------------- At position "+i);
						//System.out.println(prdct_avlbl.get(i).findElement(By.xpath("//div[@class='product-item-title px-2 my-2']//a")).getAttribute("data-product-name"));
						System.out.println(OOS_prod.getAttribute("data-product-name"));
						//String prod_class="";
						Thread.sleep(500);
						//System.out.println(OOS_prod.findElement(By.xpath("/ancestor::div[@class='product-item bg-white rounded text-center p-2']//div[@class='prodoct-availability mb-2 mx-1']//span")).getText());
						
						//System.out.println(OOS_prod1.findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span[@class='d-block pt-3 '] | //div[@class='prodoct-availability mb-2 mx-1']//a[@class='btn btn-blue btn-block alert-me-btn']//span")).getText());
						System.out.println(OOS_prod1.get(oos_ct).getText());
						//System.out.println(OOS_prod1.findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span[@class='d-block pt-3 '] | //div[@class='prodoct-availability mb-2 mx-1']//a[@class='btn btn-blue btn-block alert-me-btn']//span")).getAttribute("class"));
						
						//System.out.println(driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a/ancestor::div[@class='product-item bg-white rounded text-center p-2']//div[@class='prodoct-availability mb-2 mx-1']//span")).get(i).getText());
						//System.out.println(prdct_avlbl.get(i).findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span")).getText());
						//prod_class=prdct_avlbl.get(i).findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span")).getAttribute("class");
						//prod_class=driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='prodoct-availability mb-2 mx-1']//span")).get(i).getAttribute("class");
						//System.out.println(prod_class);
						//if(prdct_avlbl.get(i).findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span")).getText().contains("Out of Stock"))
						//if(driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='product-item-title px-2 my-2']//a/ancestor::div[@class='product-item bg-white rounded text-center p-2']//div[@class='prodoct-availability mb-2 mx-1']//span")).get(i).getText().contains("Out of Stock"))
						//if (OOS_prod.findElement(By.xpath("/ancestor::div[@class='product-item bg-white rounded text-center p-2']//div[@class='prodoct-availability mb-2 mx-1']//span")).getText().contains("Out of Stock"))
						
						
						//if(OOS_prod1.findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span")).getText().contains("Out of Stock"))	
						if(OOS_prod1.get(oos_ct).getText().contains("Out of Stock"))
						{
							oos_ct++;
							continue;
						}
						else
							oos_ct++;
						
					}
					
					if(r_price.equals(""))
					{
						r_prdct_avlbl=0;
						//System.out.println(prdct_avlbl.get(r_oos_ct).findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span")).getText());
						//div[@class='prodoct-availability mb-2 mx-1']//span
						System.out.println(OOS_prod1.get(oos_ct).getText());
						
						//oos_ct++;
						//if(prdct_avlbl.get(r_oos_ct).findElement(By.xpath("//div[@class='prodoct-availability mb-2 mx-1']//span")).getText().contains("Out of Stock"))
							//continue;
						if(OOS_prod1.get(oos_ct).getText().contains("Out of Stock"))
						{
							oos_ct++;
							continue;
						}
						else
							oos_ct++;
					}
					
					//else
					//{
					System.out.println("PrdctAvlbl is "+l_prdct_avlbl);
					System.out.println("PrdctAvlbl is "+r_prdct_avlbl);
					
					String L_PID="'";
					String R_PID="'";
						//PID.concat("'");
						//PID.concat(prodID);
						//PID.concat("'");
						L_PID=L_PID+l_prodID;
						L_PID=L_PID+"'";
				
						R_PID=R_PID+r_prodID;
						R_PID=R_PID+"'";
				
						
						System.out.println("PID is"+ L_PID);
						System.out.println("PID is"+ R_PID);
						
						btnATC_Left = driver.findElement(By.xpath("//a[contains(@onclick,"+L_PID+")]"));
						System.out.println(btnATC_Left);
						
						btnATC_Right = driver.findElement(By.xpath("//a[contains(@onclick,"+R_PID+")]"));
						System.out.println(btnATC_Right);
					
					//}
					
					
					//System.out.println("Location x is"+btnATC_Left.getLocation().x);
					//System.out.println("Location y is"+btnATC_Left.getLocation().y);
					//System.out.println("Ht is"+btnATC_Left.getSize().height);
					//System.out.println("Wd is"+btnATC_Left.getSize().width);
					
					if (btnATC_Left.getLocation().y==btnATC_Right.getLocation().y)
					{
						System.out.println("Alignment good at level "+i);
						
						System.out.println("Location x is"+btnATC_Left.getLocation().x);
						System.out.println("Location y is"+btnATC_Left.getLocation().y);
						System.out.println("Ht is"+btnATC_Left.getSize().height);
						System.out.println("Wd is"+btnATC_Left.getSize().width);
						
						System.out.println("Location x is"+btnATC_Right.getLocation().x);
						System.out.println("Location y is"+btnATC_Right.getLocation().y);
						System.out.println("Ht is"+btnATC_Right.getSize().height);
						System.out.println("Wd is"+btnATC_Right.getSize().width);
						
					}
		
					
					
			}
			
			 	
				// SPLIT FUNCTION DOES NOT WORK WITH PIPE SYMBOL DON'T KNOW ABT OTHER EXCEPTIONS
			 System.out.println("Verifying text");
			   List<WebElement>oos_pr =driver.findElements(By.xpath("//div[@class='container search-results products-group']//div[@class='col-6 product-item-wrapper p-1']//div[@class='prodoct-availability mb-2 mx-1']//span[@class='d-block pt-3 '] | //div[@class='prodoct-availability mb-2 mx-1']//a[@class='btn btn-blue btn-block alert-me-btn']//span"));
			   
				for (int k=0;k<oos_pr.size();k++)
				{
					System.out.println(oos_pr.get(k).getText());
				}
					
			
		}
}	
	
/*
String[] hrefval;
hrefval= prodRef.split("/");
prodID = hrefval[hrefval.length-1];
System.out.println("Prd ID is "+prodID);
*/
	
	
	
	
	
	
		
	
			
