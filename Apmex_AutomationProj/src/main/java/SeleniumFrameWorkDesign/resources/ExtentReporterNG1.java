package SeleniumFrameWorkDesign.resources;



import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONException;
import org.json.JSONObject;

//package rahulacademy1.resources;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.fasterxml.jackson.databind.ObjectMapper;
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
		
		extent.setSystemInfo("Tester", "Anubhuti Sharma");
		
		return extent;
        
	}
	
}


/*
**********************  BELOW IS THE CODE OF CREATING EXTENT REPORT WHEN EXECUTIPON TRIGERRED FROM JENKINS *************************** 

public class ExtentReporterNG1 
{	
	
	
	public ExtentReporterNG1() {}
	
	public static ExtentReports getReportObject() //throws JSONException, IOException
	{
		ExtentReporterNG1 obj1 =new ExtentReporterNG1();
		
		String path = System.getProperty("user.dir")+"//reports//index.html";
		String Build_No="";
		try
		{
			 Build_No= getJenkinsBuild();
		}
		catch (Exception Ex)
		{
			Ex.printStackTrace();
		}
		
		ExtentSparkReporter extentRep= new ExtentSparkReporter(path);
		
		extentRep.config().setReportName("Web Automation Results");
		extentRep.config().setDocumentTitle("Test Results");
	    
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(extentRep);
		extent.setSystemInfo("Tester", "Automation");
		extent.setSystemInfo("Build No", Build_No);
		//obj1.setBuildNo(Build_No);
		GlobalFunc.SBN=Build_No;
		
		return extent;
        
	}
	
	public static String getJenkinsBuild() throws IOException, JSONException 
	{
	    System.out.println("inside main-------->");
	    String Build_No="";
	    //JSONObject json = readJsonFromUrl("http://jenkins.myteam-aws.local:8080/job/HealthCheckerApp/api/json?tree=allBuilds[result,number,url,timestamp]");
	    JSONObject json= GlobalFunc.readJsonFromUrl("http://localhost:8080/job/Selenium%20Framework/api/json?tree=allBuilds[result,number,url,timestamp]");
	    //JSONObject json= readJsonFromUrl("http://localhost:8080/job/Selenium%20Framework/api/json?lastSuccessfulBuild[result,number,url,timestamp]");
	    //lastSuccessfulBuild
	    //JSONObject json= readJsonFromUrl("http://localhost:8080/job/Selenium%20Framework/build");
	    //http://localhost:8080/job/Selenium%20Framework/54/
	    System.out.println("Json object created: " + json);
	    System.out.println(json.toString());
	    
	    ObjectMapper mapperObject = new ObjectMapper();
	   // mapperObject.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
	   // mapperObject.setVisibility(VisibilityChecker.Std.defaultInstance().withFieldVisibility(JsonAutoDetect.Visibility.ANY));
	   
	   // HashMap<String,List<BuildInfo>> BI = mapperObject.readValue(json.toString(), new TypeReference<HashMap<String,List<BuildInfo>>>() {});
	    HashMap<String,Object> parsed = mapperObject.readValue(json.toString(), HashMap.class);
	    List<Map> data = (List) parsed.get("allBuilds");
	    
	    System.out.println(data.get(0).get("result"));
	    System.out.println(data.get(0).get("number"));
	    
	    Build_No= String.valueOf(data.get(0).get("number"));
	    
	    return Build_No;
	}
	
}


*/