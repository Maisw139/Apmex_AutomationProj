
package SeleniumFrameWorkDesign.data;
//package rahulshettyacademy1.data;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.NewAttribute;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.json.Json;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.bytebuddy.asm.Advice.Return;



public  class DataReader1 
{

	//FileInputStream fStream= Json.read("path");
 	public List<HashMap<String, String>>  getjsonDataToMap() throws IOException 
 	{
	
 		String jsonContent = FileUtils.readFileToString 				
			(new File("C://JavaCode//SelFrameworkDesign//src//test//java//SeleniumFrameWorkDesign//data//PurchaseOrder.json"),StandardCharsets.UTF_8);
 		
 		//C:\Users\Anubhooti.Sharma\eclipse-workspace\Automation2\src\test\java\SeleniumFrameWorkDesign
 		ObjectMapper mapperObject = new ObjectMapper();
	
 		List<HashMap<String, String>>data = mapperObject.readValue(jsonContent,new TypeReference<List<HashMap<String, String>>>() {}); 
	
 		return data ; 
 		//mapperObject.(jsonContent, New ReferenceType());
 	}
	
		
}