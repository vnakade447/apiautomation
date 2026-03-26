package Day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class pathAndQueryParameters {
	
	@Test
	void testQueryAndPathParams() {
		
		given()
			.pathParams("mypath","users")
			//.queryParam("firstname", "sally")
			.queryParam("id", 5)
		.when()
			.get("https://restful-booker.herokuapp.com/booking/{mypath}")
		.then()
			.statusCode(200)
			.log().all();
	}

}
