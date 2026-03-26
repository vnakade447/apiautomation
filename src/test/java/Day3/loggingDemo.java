package Day3;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class loggingDemo {
	
	@Test(priority=1)
	void tesLog() {
		
		given()
		.when()
			.get("https://www.google.com/")
		.then()
			.log().headers();
		
	}

}
