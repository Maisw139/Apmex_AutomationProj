package SeleniumFrameWorkDesign.resources;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

import org.apache.commons.mail.EmailAttachment;
import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.MultiPartEmail;
import org.json.JSONException;
import org.json.JSONObject;

public class GlobalFunc {

	public static String SBN="";
	
	public double numbValue(String price)
	{
		double value;
		String [] price2;
		System.out.println("Inside numbValue func to get price with special characters removed");
		
		price=price.replace('$', ' ');
		price=price.replaceFirst("each","  ");
		price=price.strip();
		
		int index=price.indexOf(",");
		
		System.out.println("Index/Position of , in price is"+index);

		System.out.println("price is "+price);
		
		if (index>=0)
		{
			price2=price.split(",");
			System.out.println(price2[0]+price2[1]);
			price=price2[0]+price2[1];
		}
		
		value=Double.valueOf(price);
		//Math.round(value);
		System.out.println("Value is "+value);
		return value;
	}
	
	
	// Still not sure of relevance of  defining below function as static
	private static String readAll(Reader rd) throws IOException {
	    StringBuilder sb = new StringBuilder();
	    int cp;
	    while ((cp = rd.read()) != -1) {
	        sb.append((char) cp);
	    }
	    return sb.toString();
	}

	public static JSONObject readJsonFromUrl(String url) throws IOException, JSONException {
	    
		HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
		 String user = "Anubhuti"; // username

		    //String pass = "apitokengeneratedfromjenkins"; // password or API token
		 //11630170e66b70c9be178bf5a1bb17935e
		 String pass="11630170e66b70c9be178bf5a1bb17935e";

		    String authStr = user + ":" + pass;

		    String encoding = Base64.getEncoder().encodeToString(authStr.getBytes("utf-8"));
		  
		    conn.setRequestMethod("POST");
		    conn.setDoOutput(true);
		    conn.setRequestProperty("Authorization", "Basic " + encoding);
		 //   HttpURLConnection connection = (HttpURLConnection)url.openConnection();
		
		if (conn.getResponseCode() != 200) {
	        // error occurred, get details and throw exception
	        // this uses Commons IO to read all bytes from an InputStream
	        //byte[] errorBytes = IOUtils.readFully(conn.getErrorStream(), 2048,0);
	    	byte[] errorBytes =  conn.getErrorStream().readAllBytes();
	        // if you have Java 9+ then use this instead:
	        // byte[] errorBytes = conn.getErrorStream().readFully();
	        String msg = new String(errorBytes, "UTF-8");
	        throw new IOException(msg);
	    }
		
		
		
		//InputStream is = new URL(url).openStream();
		InputStream is=conn.getInputStream();
	    try {
	        BufferedReader rd = new BufferedReader(new InputStreamReader(is, Charset.forName("UTF-8")));
	        String jsonText = readAll(rd);
	        JSONObject json = new JSONObject(jsonText);
	        return json;
	    } finally {
	        is.close();
	    }
	}
	
	public static void sendMail() 
	{
		System.out.println("Into prgram");
	
		EmailAttachment attachment = new EmailAttachment();
		//Authenticator authen = new Authenticator();
		//attachment.setPath("C:\\Users\\arili\\git\\Assignments\\Selenium\\target\\tutu.html");
	
		attachment.setPath("C:\\Users\\Anubhooti.Sharma\\eclipse-workspace\\BullionDotCom\\reports\\index.html");
		attachment.setDisposition(EmailAttachment.ATTACHMENT);
		attachment.setDescription(" Test Execution Report");
		attachment.setName("Report.html");
		
		
		// Create the email message
		
		MultiPartEmail email = new MultiPartEmail();
		//email.setHostName("smtp.gmail.com");
		email.setHostName("gw16159.fortimail.com");
		//email.setSSLOnConnect(true);
		email.setSmtpPort(25);   //465 465 587
		email.setCharset("UTF-8");
		//email.setAuthentication("mehtarohitanubhuti","August#1982" );
		//email.setAuthenticator(new DefaultAuthenticator("mehtarohitanubhuti@gmail.com", "qgwkotwdaambfqxp"));
		//email.setAuthenticator(new Authenticator("mehtarohitanubhuti@gmail.com","August#1982"));
		try {
			email.addTo("anubhooti.sharma@apmex.com","Test");
		} catch (EmailException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		try {
			email.setFrom("anubhooti.sharma@apmex.com", "Test From");
		} catch (EmailException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		//email.addTo("toemail", "Test");
		
		//email.setFrom("from email", "Me");
		email.setSubject("Automation Test Execution Report " +SBN);
		try {
			email.setMsg("Automation Test Execution Report");
		} catch (EmailException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			email.attach(attachment);
		} catch (EmailException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			email.send();
		} catch (EmailException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			System.out.println("Send email");
	
	}
	
	public String getFormattedDT()
	{
		LocalDateTime sysDate = LocalDateTime.now();
		DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("M/DD/yyyy HH:mm:ss");
		String dt = sysDate.format(myFormatObj);
		dt = dt.concat(" AM");
		return dt;
	}
	
	
}


/*

EmailAttachment attachment = new EmailAttachment();

        attachment.setPath("C:\\Users\\arili\\git\\Assignments\\Selenium\\target\\tutu.html");

        attachment.setDisposition(EmailAttachment.ATTACHMENT);
        attachment.setDescription(" Test Execution Report");
        attachment.setName("Report.html");

        // Create the email message
        MultiPartEmail email = new MultiPartEmail();
        email.setHostName("smtp.gmail.com");
        email.setSSLOnConnect(true);
        email.setSmtpPort(465);
        email.setAuthenticator(new DefaultAuthenticator("your email", "authentication_code"));
        email.addTo("toemail", "Test");
        email.setFrom("from email", "Me");
        email.setSubject("Automation Test Execution Report");
        email.setMsg("Automation Test Execution Report");
    email.attach(attachment);

        email.send();
First, we use the apac


*/

