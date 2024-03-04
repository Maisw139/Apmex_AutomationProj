package SeleniumFrameWorkDesign.resources;



//package rahulacademy1.resources;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class ExtentReporterNG1 
{	
	
	public static ExtentReports getReportObject()
	{
		
		String path = System.getProperty("user.dir")+"//reports//index.html";
	
		ExtentSparkReporter extentRep= new ExtentSparkReporter(path);
		extentRep.config().setReportName("Web Automation Results");
		extentRep.config().setDocumentTitle("Test Results");
	    
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(extentRep);
		
		extent.setSystemInfo("Tester", "Rahul Shetty");
		
		return extent;
        
	}
	
}
