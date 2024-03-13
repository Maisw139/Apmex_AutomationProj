


package SeleniumFrameWorkDesign.AbstractComponents;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//import rahulshettacademy1.pageobjects.CartPage;
//import rahulshettacademy1.pageobjects.OrdersPage;

public class AbstractComponents1 
{

	WebDriver driver;
	
	@FindBy(css="[routerLink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orders;
	

	public AbstractComponents1(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void waitForElementToAppear(By FindBy)
	{
		System.out.println("Inside wait for element to Appear By FindBy"+FindBy);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(500));
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
		System.out.println("Exiting wait for element to Appear By FindBy"+FindBy);
	}
	
	public void waitForElementToBeClickable(WebElement FindBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(500));
		wait.until(ExpectedConditions.elementToBeClickable(FindBy));
				
	}
	public void selOpt(WebElement FindBy, String val )
	{
		/*
		WebElement ele;
		for each(ele:FindBy)
		{
			if (FindBy.getText()=="val")
				
		}*/
		//waitForElementToAppear(FindBy);
		Select drpDwn = new Select(FindBy);
		//drpDwn.selectByVisibleText(val);
		drpDwn.selectByValue(val);
		
	}
	
	public void waitForElementToAppear(WebElement FindBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(500));
		wait.until(ExpectedConditions.visibilityOf(FindBy));
	}


	public void waitForElementToDisappear() throws InterruptedException
	{
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		//wait.until(ExpectedConditions.invisibilityOf(ele));
		Thread.sleep(1000);
	}
	/*
	public void moveTo(WebElement FindBy) throws InterruptedException
	{
		Actions actions = new Actions(driver);
		JavascriptExecutor js= (JavascriptExecutor)driver;
		//actions.moveToElement(driver.findElement(By.xpath("//a[text()='Audio']"))).click().build().perform();
		
		try
		{
			System.out.println(driver.getTitle());
			//driver.navigate().refresh();
			System.out.println(FindBy);
			js.executeScript("arguments[0].scrollIntoView(true);", FindBy);
			
			actions.moveToElement(FindBy).click().build().perform();
			
			System.out.println("Prod added in try of moveTo function");
		}
	//catch(Exception MoveTargetOutOfBoundsException)
		catch(Exception Exe)
		{
		
			js.executeScript("arguments[0].scrollIntoView(true);", FindBy);
			//js.executeScript("window.scrollBy(0,1000)");
			//FindBy.click();
			FindBy.click();
			System.out.println("Clicking after scrolling");
			Thread.sleep(500);
			
			//actions.moveToElement(FindBy).click().build().perform();
			System.out.println("Clicked");
		}	
		
		
	}
	*/
	public void moveTo(WebElement FindBy) throws InterruptedException
	{
		Actions actions = new Actions(driver);
		JavascriptExecutor js= (JavascriptExecutor)driver;
		//actions.moveToElement(driver.findElement(By.xpath("//a[text()='Audio']"))).click().build().perform();
			
		try
		{
			//actions.moveToElement(FindBy).click().build().perform();
			System.out.println(driver.getTitle());
			//driver.navigate().refresh();
			System.out.println(FindBy);
			FindBy.click();
			//js.executeScript("arguments[0].scrollIntoView(true);", FindBy);
			
			//actions.moveToElement(FindBy).click().build().perform();
			
			System.out.println("Prod added in try of moveTo function");
		}
	//catch(Exception MoveTargetOutOfBoundsException)
		catch(Exception Exe)
		{
		
			Thread.sleep(500);
			js.executeScript("arguments[0].scrollIntoView(true);", FindBy);
			//js.executeScript("window.scrollBy(0,1000)");
			//FindBy.click();
			
			System.out.println("Clicking after scrolling");
			
			// COMMENTED 
			//waitForElementToAppear(FindBy);
			
			Thread.sleep(500);
		
			FindBy.click();
			
			//actions.moveToElement(FindBy).click().build().perform();
			
			System.out.println("Clicked");
		}	
		
		
	}
	
	/*
	******************************************************************************
	BELOW IS THE EXAMPLE OF FUNCTIONS WHICH ARE COMMON AND CAN BE CALLED FOR ANYONE
	******************************************************************************
	public CartPage goToCartPage()
	{
		//driver.findElement(By.cssSelector("[routerLink*='cart']")).click();
		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}*/
	
	
	/*
	public OrdersPage goToOrdersPage()
	{
		orders.click();
		OrdersPage ordersPage = new OrdersPage(driver) ;
		return ordersPage;
		
	}*/
	
	
	//  Function to verify if the ajax script is still executing behind to update the controls   
	
	public void waitForAjaxControls(int timeoutInSeconds) {
		System.out.println("Querying active AJAX controls by calling jquery.active");
		//try {
			
			if (driver instanceof JavascriptExecutor) 
			{
				JavascriptExecutor jsDriver = (JavascriptExecutor) driver;
				
				for (int i = 0; i < timeoutInSeconds; i++) 
				{
					Object numberOfAjaxConnections = jsDriver.executeScript("return jQuery.active");
					// return should be a number
					
					if (numberOfAjaxConnections instanceof Long) 
					{
						Long n = (Long) numberOfAjaxConnections;
						System.out
								.println("Number of active jquery AJAX controls: "
										+ n);
						if (n.longValue() == 0L)
							break;
					}
					
					//Thread.sleep(1000);
				}
			} 
			else 
			{
				System.out.println("Web driver: " + driver
						+ " can't run javascript.");
			}
		/*} 
		catch (InterruptedException e) {
			System.out.println(e);
		}*/
	}
	
	
	/*
	******************************************************************************
	BELOW IS THE EXAMPLE OF FUNCTIONS WHICH ARE COMMON AND CAN BE CALLED FOR ANYONE
	******************************************************************************
	public CartPage goToCartPage()
	{
		//driver.findElement(By.cssSelector("[routerLink*='cart']")).click();
		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}*/
	
	
	/*
	public OrdersPage goToOrdersPage()
	{
		orders.click();
		OrdersPage ordersPage = new OrdersPage(driver) ;
		return ordersPage;
		
	}*/
		

}
