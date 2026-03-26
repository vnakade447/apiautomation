package Day3;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class cookiesDemo {
	
	//@Test(priority=1)
	void testCookies() {
		
		given()
		.when()
			.get("https://www.google.com/")
		.then()
			.cookie("AEC", "AaJma")
			.log().all();
		
	}
	
	@Test(priority=2)
	void getCookiesInfo() {
		
		Response res=given()
		.when()
			.get("https://www.google.com/");
		
		// single cookie information
		String Cookie_value=res.getCookie("AEC");
		System.out.println("value of cookie is :- "+Cookie_value);
		
		// get all cookie info 
		Map<String,String> cookies=res.getCookies();
		System.out.println("below is the list of cookies ");
		for(Map.Entry<String, String> entry:cookies.entrySet()) {
			
			System.out.println(entry.getKey()+" :- "+entry.getValue());
		}
	}

}
