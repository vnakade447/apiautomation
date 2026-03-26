package Day1;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class HTTPRequest {
	
	@Test(priority=1)
	void getUsers() {
		
		given()
		.when()
			.get("https://automationexercise.com/api/productsList")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@SuppressWarnings("unchecked")
	@Test
	void createUser() {
		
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
			.contentType("application/x-www-form-urlencoded")
			.formParams(data)
		. when()
			.post("https://automationexercise.com/api/createAccount")
		.then()
			.statusCode(200)
			//.body("responseCode", equalTo( 201))
			.body("message", equalTo("User created!"));
		
		
	}

}
