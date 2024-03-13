


package SeleniumFrameWorkDesign.testsComponents;
	
	import java.io.File;
	import java.io.FileInputStream;
	import java.io.FileNotFoundException;
	import java.io.IOException;
	import java.nio.charset.StandardCharsets;
	import java.time.Duration;
	import java.util.HashMap;
	import java.util.List;
import java.util.Map;
import java.util.Properties;
	import org.apache.commons.io.FileUtils;
//import org.junit.BeforeClass;
import org.openqa.selenium.Dimension;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
	import com.fasterxml.jackson.core.type.TypeReference;
	import com.fasterxml.jackson.databind.ObjectMapper;

import SeleniumFrameWorkDesign.pageObjects.LandingPage1;
import io.github.bonigarcia.wdm.WebDriverManager;
	//import rahulshettacademy1.pageobjects.LandingPage;

	public class BaseTest1 
	{
		public WebDriver driver;
		public LandingPage1 lp;
		
		public WebDriver initializeDriver() throws IOException
		{
			 FileInputStream fs= new FileInputStream(System.getProperty("user.dir")+"//src//main//java//SeleniumFrameWorkDesign//resources//GlobalData.properties");
			 Properties prop = new Properties(); 
			 prop.load(fs);
			 
			 String browserName=prop.getProperty("browser");
			 System.setProperty("webdriver.chrome.driver", "C:\\DailyTask\\Assignments\\WebAtumationF\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");  
			 
			//WebDriver driver = new ChromeDriver();
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			//driver.manage().window().maximize();

			 if (browserName.contains("chrome")) 
			 {
					ChromeOptions options = new ChromeOptions();
					options.addArguments("--remote-allow-origins=*");
					//WebDriverManager.chromedriver().driverVersion("116.0.5845.96").setup();
					//WebDriverManager.chromedriver().setup();
					
					String resp_Test=prop.getProperty("resp");
					 System.out.println(resp_Test);
					
					if(browserName.contains("headless"))
					{
					options.addArguments("headless");
					}		
					
					driver = new ChromeDriver(options);
					driver.manage().deleteAllCookies();
				    driver.get("chrome://settings/clearBrowserData");
					
				    if(browserName.contains("headless"))
					{
							options.addArguments("headless");
					}	
						
					if (resp_Test.contentEquals("1"))
					{
							    Map<String, Object> deviceMetrics = new HashMap<>();
								//deviceMetrics.put("width", 360);
								deviceMetrics.put("width", 390);
								//deviceMetrics.put("height", 640);
								deviceMetrics.put("height", 844);
								deviceMetrics.put("pixelRatio", 3.0);
								
								Map<String, Object> mobileEmulation = new HashMap<>();
								mobileEmulation.put("deviceMetrics", deviceMetrics);
								mobileEmulation.put("userAgent", "Mozilla/5.0 (Linux; Android 4.2.1; en-us; Nexus 5 Build/JOP40D) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.166 Mobile Safari/535.19");
								
								Map<String, Object> clientHints = new HashMap<>();
								clientHints.put("platform", "Android");
								clientHints.put("mobile", true);
								
								mobileEmulation.put("clientHints", clientHints);
								options.setExperimentalOption("mobileEmulation", mobileEmulation); 
								
								driver = new ChromeDriver(options);
								driver.manage().deleteAllCookies();
								driver.get("chrome://settings/clearBrowserData");
							
						 }
						 
						 else
						 {
							 System.out.println("Entered into else ");
							 driver = new ChromeDriver(options);
							 driver.manage().deleteAllCookies();
							 driver.get("chrome://settings/clearBrowserData");
						
							 //driver.manage().window().setSize(new Dimension(1440,900));//full screen
							 driver.manage().window().maximize();
						 }

				    
				    //driver.manage().window().setSize(new Dimension(1440,900));//full screen

			 } 
			 
			
			 
			 
			 else if (browserName.equalsIgnoreCase("firefox")) 
			 {
				 
					System.setProperty("webdriver.gecko.driver",
							"/Users/rahulshetty//documents//geckodriver");
					driver = new FirefoxDriver();
					// Firefox
			 } 
			 else if (browserName.equalsIgnoreCase("edge")) 
			 {
					// Edge
					System.setProperty("webdriver.edge.driver", "edge.exe");
					driver = new EdgeDriver();
			 }

			 
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			 //driver.manage().window().maximize();
			 return driver;
					
		}
		
		
		public  List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException
		{
			//@SuppressWarnings("deprecation")
			String jsonContent = FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
			ObjectMapper mapper = new ObjectMapper();	
			List <HashMap<String,String>> data = mapper.readValue(jsonContent,new TypeReference<List<HashMap<String,String>>>(){});
			return data;
		}
		
		//TestExecution -Driver -> testcase Fail-> Screenshot -> methodcall 
		public String getScreenshot(String testCaseName,WebDriver driver ) throws IOException
		{
			
			TakesScreenshot ts= (TakesScreenshot)driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File file = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
			FileUtils.copyFile(source, file);
			return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
			
		}
		
		//Commented out before method annotation and added beforeclass as multiple browsers were getting opened depending upon methods  
		//@BeforeMethod(alwaysRun=true)
		@BeforeClass()
		public LandingPage1 launchApplication() throws IOException
		{
				driver = initializeDriver();
			    lp = new LandingPage1(driver);
			    lp.goTo();
			    return lp;
			
		}
/*		
		@AfterMethod(alwaysRun=true)
		public void tearDown()
		{
			
			driver.close();
		}
*/		 	
	}
	

