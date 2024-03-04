package SeleniumFrameWorkDesign.data;
import SeleniumFrameWorkDesign.testDataTypes.*;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;

import SeleniumFrameWorkDesign.data.*;

public class JsonReader {

private List<LogInDetails> loginDetailsList;
private List<ProductDetails> prodDetailsList;
	

	public JsonReader(){
		loginDetailsList = getLogInData();
		prodDetailsList = getProductData();
	}
	
	

	public List<LogInDetails> getLogInData() {
		Gson gson = new Gson();
		BufferedReader bufferReader = null;
		try {
			bufferReader = new BufferedReader(new FileReader(System.getProperty("user.dir")+"//src//test//java//SeleniumFrameWorkDesign//data//PurchaseOrder3.json"));
			LogInDetails[] loginDetailsList = gson.fromJson(bufferReader, LogInDetails[].class);
			return Arrays.asList(loginDetailsList);
		}catch(FileNotFoundException e) {
			throw new RuntimeException("Json file not found at path : " );
		}finally {
			try { if(bufferReader != null) bufferReader.close();}
			catch (IOException ignore) {}
		}
	}
		
	
	public List<ProductDetails> getProductData() {
		Gson gson = new Gson();
		BufferedReader bufferReader = null;
		try {
			bufferReader = new BufferedReader(new FileReader(System.getProperty("user.dir")+"//src//test//java//SeleniumFrameWorkDesign//data//PurchaseOrder3.json"));
			ProductDetails[] prodDetailsList = gson.fromJson(bufferReader, ProductDetails[].class);
			return Arrays.asList(prodDetailsList);
		}catch(FileNotFoundException e) {
			throw new RuntimeException("Json file not found at path : " );
		}finally {
			try { if(bufferReader != null) bufferReader.close();}
			catch (IOException ignore) {}
		}
	}
	

	
/*	
	private List<Customer> getCustomerData() {
		Gson gson = new Gson();
		BufferedReader bufferReader = null;
		try {
			bufferReader = new BufferedReader(new FileReader(customerFilePath));
			Customer[] customers = gson.fromJson(bufferReader, Customer[].class);
			return Arrays.asList(customers);
		}catch(FileNotFoundException e) {
			throw new RuntimeException("Json file not found at path : " + customerFilePath);
		}finally {
			try { if(bufferReader != null) bufferReader.close();}
			catch (IOException ignore) {}
		}
	}
		
	public final Customer getCustomerByName(String customerName){
			 return customerList.stream().filter(x -> x.firstName.equalsIgnoreCase(customerName)).findAny().get();
	}
	
*/	
}
