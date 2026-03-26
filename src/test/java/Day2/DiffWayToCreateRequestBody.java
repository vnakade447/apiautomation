package Day2;

import org.json.JSONObject;
import org.testng.annotations.Test;
import java.util.HashMap;

public class DiffWayToCreateRequestBody {
	
	//1) Post request body using hashMap
	
	//@Test(priority=1)
	void testPostUsingHashmap() {
		
		HashMap data=new HashMap();
		data.put("name", "Vishal");
		data.put("email", "vishal" + System.currentTimeMillis() + "@test.com");
		data.put("password", "Test@123");
		data.put("title", "Mr");
		data.put("birth_date", "10");
		data.put("birth_month", "May");
		data.put("birth_year", "1998");
		data.put("firstname", "Vishal");
		data.put("lastname", "Nakade");
		data.put("company", "QA Company");
		data.put("address1", "Pune");
		data.put("address2", "Maharashtra");
		data.put("country", "India");
		data.put("zipcode", "411001");
		data.put("state", "MH");
		data.put("city", "Pune");
		data.put("mobile_number", "9999999999");
		
		given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("https://automationexercise.com/api/createAccount")
		.then()
			.statusCode(200)
			//.body("name", equalTo("Vishal"))
			//.body("city", equalTo("Pune"))
			//.header("Content-Type", "text/html; charset=utf-8")
			.log().all();
			
	}
	
	//deletion 
	@Test(priority=2)
	void testDelete() {
		
		given()
		.when()
			.delete("https://automationexercise.com/api/deleteAccount")
		.then()
			.statusCode(200);
		
	}
	
	//2) post request using org.json
	
	@Test(priority=1)
	void usingJsonObject() {
		
		JSONObject data=new JSONObject();
		data.put("name", "Vishal");
		data.put("email", "vishal" + System.currentTimeMillis() + "@test.com");
		data.put("password", "Test@123");
		data.put("title", "Mr");
		data.put("birth_date", "10");
		data.put("birth_month", "May");
		data.put("birth_year", "1998");
		data.put("firstname", "Vishal");
		data.put("lastname", "Nakade");
		data.put("company", "QA Company");
		data.put("address1", "Pune");
		data.put("address2", "Maharashtra");
		data.put("country", "India");
		data.put("zipcode", "411001");
		data.put("state", "MH");
		data.put("city", "Pune");
		data.put("mobile_number", "9999999999");
		
		given()
			.contentType("application/json")
			.body(data.toString())
		.when()
			.post("https://automationexercise.com/api/createAccount")
		.then()
			.statusCode(200);
	}
	
	//3) post request body using pojo class
	
	void postRequestUsingPOJO() {
		
		POJO_PostRequest data=new POJO_PostRequest();
		data.setName("Vishal");
		
	}
	
	
	
	

}
