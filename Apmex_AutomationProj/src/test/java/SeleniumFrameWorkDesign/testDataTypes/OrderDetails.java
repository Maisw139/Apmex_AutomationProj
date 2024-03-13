package SeleniumFrameWorkDesign.testDataTypes;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OrderDetails 
{
		
		private String userAgent;
	    //private String deviceMetrics;
		private Boolean mobile;
		private Boolean touch;
		private String platform;
		private String platformVersion;
	    //private String brandName;
	    //private String ownerName;
	    
		
		
	    @SuppressWarnings("unchecked")
	    @JsonProperty("deviceMetrics")
	    private void unpackNested(Map<String,String> deviceMetrics) {
	        this.mobile =  Boolean.valueOf(deviceMetrics.get("mobile"));
	        this.touch = Boolean.valueOf(deviceMetrics.get("touch"));
	    }
	    
	    @SuppressWarnings("unchecked")
	    @JsonProperty("clientHints")
	    private void unpackNested1(Map<String,String> clientHints) {
	        this.platform = (String)clientHints.get("platform");
	        this.platformVersion = (String)clientHints.get("platformVersion");
	    }
	    
	  
	    @JsonProperty("userAgent")
	    public void setUA(String userAgent)
	    {
	    	this.userAgent=(String)userAgent;
	    }
	    
	    
	    public String getUA()
	    {
	    	return this.userAgent;
	    }
	   
	    public Boolean getDMmobile()
	    {
	    	return this.mobile;
	    }
	   
	    public Boolean getDMtouch()
	    {
	    	return this.touch;
	    }
	    public String getCHplatform()
	    {
	    	return this.platform;
	    }
	    public String getCHplatformVersion()
	    {
	    	return this.platformVersion;
	    }

}
	
	

