package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
//import io.restassured.http.Header;
//import io.restassured.http.Headers;
//import io.restassured.response.Response;
//import static io.restassured.RestAssured.*;

public class logging {
	@Test(priority=1)
	void testLogging() {
		given()
		.when()
			.get("https://google.com")
		
		.then()
			//.log().body();
			//.log().cookies();
			.log().headers();
	
	}

}
